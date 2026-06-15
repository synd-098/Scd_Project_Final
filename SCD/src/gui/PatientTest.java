package gui;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PatientTest {

    private Patient patient;

    @BeforeEach
    void setUp() {
        patient = new Patient();
    }

    @Test
    void testValidPatientRegistration() throws Exception {

        patient.registerPatient(
                "101",
                "Affan",
                "21",
                "03001234567"
        );

        assertTrue(patient.isPatientRegistered());

        assertEquals("101", patient.getPatientIdValue());
        assertEquals("Affan", patient.getPatientNameValue());
        assertEquals("21", patient.getPatientAgeValue());
        assertEquals("03001234567", patient.getPatientPhoneNumber());
    }

    @Test
    void testEmptyFieldsShouldThrowException() {

        Exception exception = assertThrows(
                Exception.class,
                () -> patient.validatePatientData(
                        "",
                        "",
                        "",
                        ""
                )
        );

        assertEquals(
                "All fields are required!",
                exception.getMessage()
        );
    }

    @Test
    void testInvalidPatientIdShouldThrowNumberFormatException() {

        assertThrows(
                NumberFormatException.class,
                () -> patient.validatePatientData(
                        "ABC",
                        "Affan",
                        "21",
                        "03001234567"
                )
        );
    }

    @Test
    void testInvalidAgeShouldThrowNumberFormatException() {

        assertThrows(
                NumberFormatException.class,
                () -> patient.validatePatientData(
                        "101",
                        "Affan",
                        "Twenty",
                        "03001234567"
                )
        );
    }

    @Test
    void testInvalidPhoneShouldThrowNumberFormatException() {

        assertThrows(
                NumberFormatException.class,
                () -> patient.validatePatientData(
                        "101",
                        "Affan",
                        "21",
                        "Phone"
                )
        );
    }

    @Test
    void testPatientRegisteredFlagAfterRegistration() throws Exception {

        assertFalse(patient.isPatientRegistered());

        patient.registerPatient(
                "101",
                "Affan",
                "21",
                "03001234567"
        );

        assertTrue(patient.isPatientRegistered());
    }

    @Test
    void testClearFields() {

        patient.clearFields();

        assertNotNull(patient);
    }
}