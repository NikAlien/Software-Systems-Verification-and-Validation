package ro.ssvv_v1;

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
class ExampleTest {
    Validator<Student> studentValidator = new StudentValidator();
    Validator<Tema> temaValidator = new TemaValidator();
    Validator<Nota> notaValidator = new NotaValidator();

    StudentXMLRepository fileRepository1 = new StudentXMLRepository(studentValidator, "studenti.xml");
    TemaXMLRepository fileRepository2 = new TemaXMLRepository(temaValidator, "teme.xml");
    NotaXMLRepository fileRepository3 = new NotaXMLRepository(notaValidator, "note.xml");

    Service service = new Service(fileRepository1, fileRepository2, fileRepository3);

    @Test
    void testAddStudentWithGroupBelowMinThreshold() {
        int verdict = service.saveStudent("idT1", "nume", 110);
        assertEquals(0, verdict, "Student shouldn't have been added.");
    }

    @Test
    void testAddStudentWithGroupAtMinThreshold() {
        int verdict = service.saveStudent("idT2", "nume", 111);
        assertEquals(1, verdict, "Student should have been added.");
    }

    @Test
    void testAddStudentWithGroupAboveMinThreshold() {
        int verdict = service.saveStudent("idT3", "nume", 112);
        assertEquals(1, verdict, "Student should have been added.");
    }

    @Test
    void testAddStudentWithGroupBelowMaxThreshold() {
        int verdict = service.saveStudent("idT4", "nume", 936);
        assertEquals(1, verdict, "Student should have been added.");
    }

    @Test
    void testAddStudentWithGroupAtMaxThreshold() {
        int verdict = service.saveStudent("idT5", "nume", 937);
        assertEquals(1, verdict, "Student should have been added.");
    }

    @Test
    void testAddStudentWithGroupAboveMaxThreshold() {
        int verdict = service.saveStudent("idT6", "nume", 938);
        assertEquals(0, verdict, "Student shouldn't have been added.");
    }

    @Test
    void testAddStudentWithEmptyID() {
        int verdict = service.saveStudent("", "nume", 350);
        assertEquals(0, verdict, "Student shouldn't have been added.");
    }

    @Test
    void testAddStudentWithEmptyName() {
        int verdict = service.saveStudent("idT8", "", 350);
        assertEquals(0, verdict, "Student shouldn't have been added.");
    }

    @Test
    void testAddStudentWithNullName() {
        int verdict = service.saveStudent("idT9", null, 350);
        assertEquals(0, verdict, "Student shouldn't have been added.");
    }

    @Test
    void testAddStudentWithNullID() {
        int verdict = service.saveStudent(null, "name", 350);
        assertEquals(0, verdict, "Student shouldn't have been added.");
    }

    @Test
    void testAddStudentWithNegativeGroup() {
        int verdict = service.saveStudent("idT11", "name", -1);
        assertEquals(0, verdict, "Student shouldn't have been added.");
    }
}
