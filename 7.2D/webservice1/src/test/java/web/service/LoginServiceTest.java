package web.service;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginServiceTest {

    private WebDriver driver;
    private String baseUrl;

    // Update this path to your actual login.html file location
    private static final String LOGIN_HTML_PATH =
            "file:///C:/Users/YourName/eclipse-workspace/task7_1P/pages/login.html";

    @Before
    public void setUp() {
        // Update this path to your actual chromedriver location
        System.setProperty("webdriver.chrome.driver",
                "/Users/rahulsheoran/Downloads/chromedriver-mac-x64/chromedriver");

        driver = new ChromeDriver();
        baseUrl = "/Users/rahulsheoran/Documents/Semester 4/sit333/P tasks /7.1/7.1P-resources/pages/login.html";

        // Reset test users before every test
        LoginService.clearDatabase();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void sleep(long seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // =========================
    // HAPPY PATH TEST
    // =========================

    @Test
    public void testFunctionalLogin_Success_ValidCredentials() {
        driver.navigate().to(baseUrl);
        sleep(2);

        driver.findElement(By.id("username")).sendKeys("ahsan");
        driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
        driver.findElement(By.id("dob")).sendKeys("1990-05-15");
        driver.findElement(By.cssSelector("[type=submit]")).click();

        sleep(2);

        Assert.assertEquals("Valid login should return success",
                "success", driver.getTitle());
    }

    // =========================
    // WRONG CREDENTIAL TESTS
    // =========================

    @Test
    public void testFunctionalLogin_Fail_WrongPassword() {
        driver.navigate().to(baseUrl);
        sleep(2);

        driver.findElement(By.id("username")).sendKeys("ahsan");
        driver.findElement(By.id("passwd")).sendKeys("wrong_password");
        driver.findElement(By.id("dob")).sendKeys("1990-05-15");
        driver.findElement(By.cssSelector("[type=submit]")).click();

        sleep(2);

        Assert.assertEquals("Wrong password should fail",
                "fail", driver.getTitle());
    }

    @Test
    public void testFunctionalLogin_Fail_WrongUsername() {
        driver.navigate().to(baseUrl);
        sleep(2);

        driver.findElement(By.id("username")).sendKeys("wrong");
        driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
        driver.findElement(By.id("dob")).sendKeys("1990-05-15");
        driver.findElement(By.cssSelector("[type=submit]")).click();

        sleep(2);

        Assert.assertEquals("Wrong username should fail",
                "fail", driver.getTitle());
    }

    @Test
    public void testFunctionalLogin_Fail_WrongDOB() {
        driver.navigate().to(baseUrl);
        sleep(2);

        driver.findElement(By.id("username")).sendKeys("ahsan");
        driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
        driver.findElement(By.id("dob")).sendKeys("2000-01-01");
        driver.findElement(By.cssSelector("[type=submit]")).click();

        sleep(2);

        Assert.assertEquals("Wrong DOB should fail",
                "fail", driver.getTitle());
    }

    // =========================
    // EMPTY FIELD TESTS
    // =========================

    @Test
    public void testFunctionalLogin_Fail_EmptyUsername() {
        driver.navigate().to(baseUrl);
        sleep(2);

        driver.findElement(By.id("username")).sendKeys("");
        driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
        driver.findElement(By.id("dob")).sendKeys("1990-05-15");
        driver.findElement(By.cssSelector("[type=submit]")).click();

        sleep(2);

        Assert.assertEquals("Empty username should fail",
                "fail", driver.getTitle());
    }

    @Test
    public void testFunctionalLogin_Fail_EmptyPassword() {
        driver.navigate().to(baseUrl);
        sleep(2);

        driver.findElement(By.id("username")).sendKeys("ahsan");
        driver.findElement(By.id("passwd")).sendKeys("");
        driver.findElement(By.id("dob")).sendKeys("1990-05-15");
        driver.findElement(By.cssSelector("[type=submit]")).click();

        sleep(2);

        Assert.assertEquals("Empty password should fail",
                "fail", driver.getTitle());
    }

    @Test
    public void testFunctionalLogin_Fail_EmptyDOB() {
        driver.navigate().to(baseUrl);
        sleep(2);

        driver.findElement(By.id("username")).sendKeys("ahsan");
        driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
        driver.findElement(By.id("dob")).sendKeys("");
        driver.findElement(By.cssSelector("[type=submit]")).click();

        sleep(2);

        Assert.assertEquals("Empty DOB should fail",
                "fail", driver.getTitle());
    }

    @Test
    public void testFunctionalLogin_Fail_AllFieldsEmpty() {
        driver.navigate().to(baseUrl);
        sleep(2);

        driver.findElement(By.id("username")).sendKeys("");
        driver.findElement(By.id("passwd")).sendKeys("");
        driver.findElement(By.id("dob")).sendKeys("");
        driver.findElement(By.cssSelector("[type=submit]")).click();

        sleep(2);

        Assert.assertEquals("All empty fields should fail",
                "fail", driver.getTitle());
    }

    // =========================
    // FORMAT VALIDATION TESTS
    // =========================

    @Test
    public void testFunctionalLogin_Fail_InvalidDOBFormat_WrongSeparator() {
        driver.navigate().to(baseUrl);
        sleep(2);

        driver.findElement(By.id("username")).sendKeys("ahsan");
        driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
        driver.findElement(By.id("dob")).sendKeys("1990/05/15");
        driver.findElement(By.cssSelector("[type=submit]")).click();

        sleep(2);

        Assert.assertEquals("DOB with wrong separator should fail",
                "fail", driver.getTitle());
    }

    @Test
    public void testFunctionalLogin_Fail_InvalidDOBFormat_MMDDYYYY() {
        driver.navigate().to(baseUrl);
        sleep(2);

        driver.findElement(By.id("username")).sendKeys("ahsan");
        driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
        driver.findElement(By.id("dob")).sendKeys("05-15-1990");
        driver.findElement(By.cssSelector("[type=submit]")).click();

        sleep(2);

        Assert.assertEquals("MM-DD-YYYY DOB should fail",
                "fail", driver.getTitle());
    }

    // =========================
    // NON-EXISTENT USER TEST
    // =========================

    @Test
    public void testFunctionalLogin_Fail_NonExistentUser() {
        driver.navigate().to(baseUrl);
        sleep(2);

        driver.findElement(By.id("username")).sendKeys("nonexistent123");
        driver.findElement(By.id("passwd")).sendKeys("somepass");
        driver.findElement(By.id("dob")).sendKeys("1990-01-01");
        driver.findElement(By.cssSelector("[type=submit]")).click();

        sleep(2);

        Assert.assertEquals("Non-existent user should fail",
                "fail", driver.getTitle());
    }

    // =========================
    // EDGE CASE TESTS
    // =========================

    @Test
    public void testFunctionalLogin_Fail_VeryLongUsername() {
        driver.navigate().to(baseUrl);
        sleep(2);

        String longUsername = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";
        driver.findElement(By.id("username")).sendKeys(longUsername);
        driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
        driver.findElement(By.id("dob")).sendKeys("1990-05-15");
        driver.findElement(By.cssSelector("[type=submit]")).click();

        sleep(2);

        Assert.assertEquals("Very long username should fail",
                "fail", driver.getTitle());
    }

    @Test
    public void testFunctionalLogin_Fail_SpecialCharactersInUsername() {
        driver.navigate().to(baseUrl);
        sleep(2);

        driver.findElement(By.id("username")).sendKeys("ahsan!@#$%");
        driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
        driver.findElement(By.id("dob")).sendKeys("1990-05-15");
        driver.findElement(By.cssSelector("[type=submit]")).click();

        sleep(2);

        Assert.assertEquals("Special characters in username should fail",
                "fail", driver.getTitle());
    }

    @Test
    public void testFunctionalLogin_Fail_UsernameWithWhitespace() {
        driver.navigate().to(baseUrl);
        sleep(2);

        driver.findElement(By.id("username")).sendKeys(" ahsan ");
        driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
        driver.findElement(By.id("dob")).sendKeys("1990-05-15");
        driver.findElement(By.cssSelector("[type=submit]")).click();

        sleep(2);

        Assert.assertEquals("Whitespace username should fail",
                "fail", driver.getTitle());
    }

    // =========================
    // MULTI-USER VALID LOGIN TEST
    // =========================

    @Test
    public void testFunctionalLogin_Success_MultipleValidUsers() {
        // Test john
        driver.navigate().to(baseUrl);
        sleep(2);

        driver.findElement(By.id("username")).sendKeys("john");
        driver.findElement(By.id("passwd")).sendKeys("john123");
        driver.findElement(By.id("dob")).sendKeys("1985-08-22");
        driver.findElement(By.cssSelector("[type=submit]")).click();

        sleep(2);
        Assert.assertEquals("John should login successfully",
                "success", driver.getTitle());

        // Test jane
        driver.navigate().to(baseUrl);
        sleep(2);

        driver.findElement(By.id("username")).sendKeys("jane");
        driver.findElement(By.id("passwd")).sendKeys("jane456");
        driver.findElement(By.id("dob")).sendKeys("2000-12-01");
        driver.findElement(By.cssSelector("[type=submit]")).click();

        sleep(2);
        Assert.assertEquals("Jane should login successfully",
                "success", driver.getTitle());
    }
}