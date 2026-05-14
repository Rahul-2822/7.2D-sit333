package web.service;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class LoginServiceUnitTest {

    @Before
    public void setUp() {
        LoginService.clearDatabase();
    }

    @Test
    public void testLogin_ValidCredentials() {
        Assert.assertTrue(LoginService.login("ahsan", "ahsan_pass", "1990-05-15"));
    }

    @Test
    public void testLogin_WrongUsername() {
        Assert.assertFalse(LoginService.login("wrong", "ahsan_pass", "1990-05-15"));
    }

    @Test
    public void testLogin_WrongPassword() {
        Assert.assertFalse(LoginService.login("ahsan", "wrong", "1990-05-15"));
    }

    @Test
    public void testLogin_WrongDOB() {
        Assert.assertFalse(LoginService.login("ahsan", "ahsan_pass", "2000-01-01"));
    }

    @Test
    public void testLogin_EmptyUsername() {
        Assert.assertFalse(LoginService.login("", "ahsan_pass", "1990-05-15"));
    }

    @Test
    public void testLogin_EmptyPassword() {
        Assert.assertFalse(LoginService.login("ahsan", "", "1990-05-15"));
    }

    @Test
    public void testLogin_EmptyDOB() {
        Assert.assertFalse(LoginService.login("ahsan", "ahsan_pass", ""));
    }

    @Test
    public void testLogin_NullValues() {
        Assert.assertFalse(LoginService.login(null, null, null));
    }

    @Test
    public void testLogin_InvalidDOBFormat() {
        Assert.assertFalse(LoginService.login("ahsan", "ahsan_pass", "15-05-1990"));
    }

    @Test
    public void testLogin_SpecialCharactersUsername() {
        Assert.assertFalse(LoginService.login("ahsan@123", "ahsan_pass", "1990-05-15"));
    }
}