package ro.ssvv_v1;

import io.qameta.allure.internal.shadowed.jackson.databind.exc.ValueInstantiationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import ro.ssvv_v1.console.*;
import ro.ssvv_v1.domain.*;
import ro.ssvv_v1.repository.*;
import ro.ssvv_v1.service.*;
import ro.ssvv_v1.validation.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@Tag("ExamplePack")
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class IntegrationTestMockito {

    @Mock
    StudentXMLRepository studentRepo;
    @Mock
    TemaXMLRepository temaRepo;
    @Mock
    NotaXMLRepository notaRepo;

    Service service;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new Service(studentRepo, temaRepo, notaRepo);
    }

    // Level 1: Test addStudent in isolation
    @Test
    void testAddStudent() {
        when(studentRepo.save(any(Student.class))).thenReturn(null); // Success case
        when(studentRepo.delete("idT2")).thenReturn(null);
        String id = "idT2";
        String name = "nume";
        int group = 111;

        int verdict = service.saveStudent(id, name, group);

        assertEquals(1, verdict, "Student should be added successfully");

        service.deleteStudent(id);
    }

    // Level 2: Integration test for addStudent + addAssignment
    @Test
    void testIntegrationAddAssignmentStudent() {
        when(studentRepo.save(any(Student.class))).thenReturn(null);
        when(studentRepo.findOne("idT2")).thenReturn(new Student("idT2", "nume", 111));

        when(temaRepo.save(any(Tema.class))).thenReturn(null);

        when(studentRepo.delete("idT2")).thenReturn(null);
        when(temaRepo.delete("101")).thenReturn(null);

        int verdict = service.saveStudent("idT2", "nume", 111);
        assertEquals(1, verdict, "Student should be added first");

        verdict = service.saveTema("101", "lol", 4, 2);
        assertEquals(0, verdict, "Assignment should be added after student");

        service.deleteTema("101");
        service.deleteStudent("idT2");
    }

    @Test
    void integrationTestAll() {
        Student mockStudent = new Student("idT3", "nume2", 111);
        when(studentRepo.save(any(Student.class))).thenReturn(null);
        when(studentRepo.findOne("idT3")).thenReturn(mockStudent);

        Tema mockAssignment = new Tema("102", "NewTema", 4, 2);
        when(temaRepo.save(any(Tema.class))).thenReturn(null);
        when(temaRepo.findOne("102")).thenReturn(mockAssignment);

        when(notaRepo.save(any(Nota.class))).thenReturn(null);

        when(studentRepo.delete("idT3")).thenReturn(null);
        when(temaRepo.delete("102")).thenReturn(null);
        when(notaRepo.delete(new Pair<>("idT3", "102"))).thenReturn(null);

        int verdict = service.saveStudent("idT3", "nume2", 111);
        assertEquals(1, verdict, "Student should be added first");

        verdict = service.saveTema("102", "NewTema", 4, 2);
        assertEquals(0, verdict, "Assignment should be added second");

        verdict = service.saveNota("idT3", "102", 7.5, 3, "Good");
        assertEquals(1, verdict, "Grade should be added last");


        service.deleteTema("102");
        service.deleteStudent("idT3");
        notaRepo.delete(new Pair<>("idT3", "102"));
    }
}
