package web.service;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class RegistrationServiceTest {

    @Before
    public void setup() {
        RegistrationService.clearUsers();
    }

    @Test
    public void testSuccessfulRegistration() {
        String result = RegistrationService.register(
                "rahul123", "password123", "password123",
                "Rahul", "Sheoran", "rahul@test.com", "2001-05-10");

        Assert.assertEquals("Registration successful.", result);
    }

    @Test
    public void testNullFieldRegistration() {
        String result = RegistrationService.register(
                null, "password123", "password123",
                "Rahul", "Sheoran", "rahul@test.com", "2001-05-10");

        Assert.assertEquals("Registration failed: fields cannot be null.", result);
    }

    @Test
    public void testEmptyFieldRegistration() {
        String result = RegistrationService.register(
                "", "password123", "password123",
                "Rahul", "Sheoran", "rahul@test.com", "2001-05-10");

        Assert.assertEquals("Registration failed: all fields are required.", result);
    }

    @Test
    public void testShortUsername() {
        String result = RegistrationService.register(
                "rah", "password123", "password123",
                "Rahul", "Sheoran", "rahul@test.com", "2001-05-10");

        Assert.assertEquals("Registration failed: username must be at least 4 characters.", result);
    }

    @Test
    public void testShortPassword() {
        String result = RegistrationService.register(
                "rahul123", "123", "123",
                "Rahul", "Sheoran", "rahul@test.com", "2001-05-10");

        Assert.assertEquals("Registration failed: password must be at least 6 characters.", result);
    }

    @Test
    public void testPasswordMismatch() {
        String result = RegistrationService.register(
                "rahul123", "password123", "password456",
                "Rahul", "Sheoran", "rahul@test.com", "2001-05-10");

        Assert.assertEquals("Registration failed: passwords do not match.", result);
    }

    @Test
    public void testInvalidEmail() {
        String result = RegistrationService.register(
                "rahul123", "password123", "password123",
                "Rahul", "Sheoran", "rahultest.com", "2001-05-10");

        Assert.assertEquals("Registration failed: invalid email format.", result);
    }

    @Test
    public void testInvalidDOBFormat() {
        String result = RegistrationService.register(
                "rahul123", "password123", "password123",
                "Rahul", "Sheoran", "rahul@test.com", "10-05-2001");

        Assert.assertEquals("Registration failed: date of birth must be in yyyy-mm-dd format.", result);
    }

    @Test
    public void testDuplicateUsername() {
        RegistrationService.register(
                "rahul123", "password123", "password123",
                "Rahul", "Sheoran", "rahul@test.com", "2001-05-10");

        String result = RegistrationService.register(
                "rahul123", "password123", "password123",
                "Rahul", "Sheoran", "rahul2@test.com", "2001-05-10");

        Assert.assertEquals("Registration failed: username already exists.", result);
    }
}