package gui;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LoginTest {

    private Login login;

    @BeforeEach
    void setUp() {
        login = new Login();
    }

    @Test
    void testValidateLoginValidInput() {

        assertDoesNotThrow(() ->
                login.validateLogin(
                        "Affan",
                        "12345"
                )
        );
    }

    @Test
    void testValidateLoginEmptyUsername() {

        Exception exception = assertThrows(
                Exception.class,
                () -> login.validateLogin(
                        "",
                        "12345"
                )
        );

        assertEquals(
                "Username or Password is empty!",
                exception.getMessage()
        );
    }

    @Test
    void testValidateLoginEmptyPassword() {

        Exception exception = assertThrows(
                Exception.class,
                () -> login.validateLogin(
                        "Affan",
                        ""
                )
        );

        assertEquals(
                "Username or Password is empty!",
                exception.getMessage()
        );
    }

    @Test
    void testValidateLoginBothEmpty() {

        Exception exception = assertThrows(
                Exception.class,
                () -> login.validateLogin(
                        "",
                        ""
                )
        );

        assertEquals(
                "Username or Password is empty!",
                exception.getMessage()
        );
    }

    @Test
    void testValidateLoginUsernameWithSpaces() {

        Exception exception = assertThrows(
                Exception.class,
                () -> login.validateLogin(
                        "   ",
                        "12345"
                )
        );

        assertEquals(
                "Username or Password is empty!",
                exception.getMessage()
        );
    }

    @Test
    void testValidateLoginPasswordWithSpaces() {

        Exception exception = assertThrows(
                Exception.class,
                () -> login.validateLogin(
                        "Affan",
                        "   "
                )
        );

        assertEquals(
                "Username or Password is empty!",
                exception.getMessage()
        );
    }

    @Test
    void testIsLoginValidReturnsTrue() {

        assertTrue(
                login.isLoginValid(
                        "Affan",
                        "12345"
                )
        );
    }

    @Test
    void testIsLoginValidReturnsFalseForEmptyUsername() {

        assertFalse(
                login.isLoginValid(
                        "",
                        "12345"
                )
        );
    }

    @Test
    void testIsLoginValidReturnsFalseForEmptyPassword() {

        assertFalse(
                login.isLoginValid(
                        "Affan",
                        ""
                )
        );
    }

    @Test
    void testIsLoginValidReturnsFalseForBothEmpty() {

        assertFalse(
                login.isLoginValid(
                        "",
                        ""
                )
        );
    }
}