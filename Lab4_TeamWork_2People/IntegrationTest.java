package ro.ssvv_v1;

import io.qameta.allure.internal.shadowed.jackson.databind.exc.ValueInstantiationException;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import ro.ssvv_v1.console.*;
import ro.ssvv_v1.domain.*;
import ro.ssvv_v1.repository.*;
import ro.ssvv_v1.service.*;
import ro.ssvv_v1.validation.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag("ExamplePack")
public class IntegrationTest {

    Validator<Student> studentValidator = new StudentValidator();
    Validator<Tema> temaValidator = new TemaValidator();
    Validator<Nota> notaValidator = new NotaValidator();

    StudentXMLRepository fileRepository1 = new StudentXMLRepository(studentValidator, "studenti.xml");
    TemaXMLRepository fileRepository2 = new TemaXMLRepository(temaValidator, "teme.xml");
    NotaXMLRepository fileRepository3 = new NotaXMLRepository(notaValidator, "note.xml");

    Service service = new Service(fileRepository1, fileRepository2, fileRepository3);

    @Test
    void testAddStudent() {
        int verdict = service.saveStudent("idT2", "nume", 111);
        assertEquals(1, verdict, "Student should have been added.");
    }

    @Test
    void testIntegrationAddAssignmentStudent() {
        int verdict = service.saveStudent("idT2", "nume", 111);
        assertEquals(1, verdict, "Student should have been added.");

        verdict = service.saveTema("101", "lol", 4, 2);
        assertEquals(0, verdict, "Tema should have been added.");
        service.deleteTema("101");
    }

    @Test
    void integrationTest() {
        int verdict = service.saveStudent("idT3", "nume2", 111);
        assertEquals(1, verdict, "Student should have been added.");

        verdict = service.saveTema("102", "NewTema", 4, 2);
        assertEquals(0, verdict, "Tema should have been added.");

        verdict = service.saveNota("idT3", "102", 7.5, 3, "Good");
        assertEquals(0, verdict, "Nota should have been added.");
        service.deleteTema("102");
    }
}
