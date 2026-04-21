import com.example.prilozenie.utils.ValidationHelper;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DatabaseConnectorTest {

    @Test
    void testValidateRegistration_EmptyFields() {
        ValidationHelper helper = new ValidationHelper();
        boolean result = helper.validateRegistration("",  "login", "pass123", "pass123");
        assertFalse(result);
    }

    @Test
    void testValidateRegistration_PasswordMismatch() {
        ValidationHelper helper = new ValidationHelper();
        boolean result = helper.validateRegistration("Name", "login", "pass123", "pass321");
        assertFalse(result);
    }

    @Test
    void testValidateRegistration_PasswordTooShort() {
        ValidationHelper helper = new ValidationHelper();
        boolean result = helper.validateRegistration("Name", "login", "123", "123");
        assertFalse(result);
    }

    @Test
    void testValidateRegistration_Success() {
        ValidationHelper helper = new ValidationHelper();
        boolean result = helper.validateRegistration("Name", "login", "password123", "password123");
        assertTrue(result);
    }

    @Test
    void testValidateProductForm_EmptyName() {
        ValidationHelper helper = new ValidationHelper();
        boolean result = helper.validateProductForm("", "Кольцо", "Золото", "585", "5000");
        assertFalse(result);
    }

    @Test
    void testValidateProductForm_InvalidProba() {
        ValidationHelper helper = new ValidationHelper();
        boolean result = helper.validateProductForm("Кольцо", "Кольцо", "Золото", "-100", "5000");
        assertFalse(result);
    }

    @Test
    void testValidateProductForm_InvalidPrice() {
        ValidationHelper helper = new ValidationHelper();
        boolean result = helper.validateProductForm("Кольцо", "Кольцо", "Золото", "585", "-500");
        assertFalse(result);
    }

    @Test
    void testValidatePayment_CardNumber() {
        ValidationHelper helper = new ValidationHelper();
        boolean result = helper.validatePaymentData("1234", "12/25", "123");
        assertFalse(result);
    }

    @Test
    void testValidatePayment_Cvv() {
        ValidationHelper helper = new ValidationHelper();
        boolean result = helper.validatePaymentData("1234567890123456", "12/25", "12");
        assertFalse(result);
    }

    @Test
    void testValidatePayment_Success() {
        ValidationHelper helper = new ValidationHelper();
        boolean result = helper.validatePaymentData("1234567890123456", "12/25", "123");
        assertTrue(result);
    }
}