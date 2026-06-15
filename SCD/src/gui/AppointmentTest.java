package gui;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppointmentTest {

    private Appointment appointment;

    @BeforeEach
    void setUp() {
        appointment = new Appointment(
                "P001",
                "Affan",
                "03001234567"
        );
    }

    @Test
    void testGenerateAppointmentDetails() {

        String result = appointment.generateAppointmentDetails(
                "101",
                "Dr. Ali",
                "15",
                "June"
        );

        assertTrue(result.contains("Appointment ID: 101"));
        assertTrue(result.contains("Patient ID: P001"));
        assertTrue(result.contains("Patient Name: Affan"));
        assertTrue(result.contains("Doctor: Dr. Ali"));
        assertTrue(result.contains("Appointment Date: 15 June"));
        assertTrue(result.contains("03001234567"));
    }

    @Test
    void testValidateAppointmentValidInput() {

        assertDoesNotThrow(() ->
                appointment.validateAppointment(
                        "101",
                        "15",
                        "Dr. Ali"
                )
        );
    }

    @Test
    void testValidateAppointmentEmptyAppointmentId() {

        Exception exception = assertThrows(
                Exception.class,
                () -> appointment.validateAppointment(
                        "",
                        "15",
                        "Dr. Ali"
                )
        );

        assertEquals(
                "Please fill all fields!",
                exception.getMessage()
        );
    }

    @Test
    void testValidateAppointmentEmptyDate() {

        Exception exception = assertThrows(
                Exception.class,
                () -> appointment.validateAppointment(
                        "101",
                        "",
                        "Dr. Ali"
                )
        );

        assertEquals(
                "Please fill all fields!",
                exception.getMessage()
        );
    }

    @Test
    void testValidateAppointmentDateLessThanOne() {

        Exception exception = assertThrows(
                Exception.class,
                () -> appointment.validateAppointment(
                        "101",
                        "0",
                        "Dr. Ali"
                )
        );

        assertEquals(
                "Date must be between 1 and 31!",
                exception.getMessage()
        );
    }

    @Test
    void testValidateAppointmentDateGreaterThanThirtyOne() {

        Exception exception = assertThrows(
                Exception.class,
                () -> appointment.validateAppointment(
                        "101",
                        "35",
                        "Dr. Ali"
                )
        );

        assertEquals(
                "Date must be between 1 and 31!",
                exception.getMessage()
        );
    }

    @Test
    void testValidateAppointmentNoDoctorSelected() {

        Exception exception = assertThrows(
                Exception.class,
                () -> appointment.validateAppointment(
                        "101",
                        "15",
                        ""
                )
        );

        assertEquals(
                "Please select a doctor!",
                exception.getMessage()
        );
    }

    @Test
    void testValidateAppointmentInvalidAppointmentId() {

        assertThrows(
                NumberFormatException.class,
                () -> appointment.validateAppointment(
                        "ABC",
                        "15",
                        "Dr. Ali"
                )
        );
    }

    @Test
    void testValidateAppointmentInvalidDate() {

        assertThrows(
                NumberFormatException.class,
                () -> appointment.validateAppointment(
                        "101",
                        "ABC",
                        "Dr. Ali"
                )
        );
    }
}