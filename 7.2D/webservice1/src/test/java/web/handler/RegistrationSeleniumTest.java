package web.handler;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegistrationSeleniumTest {

    @Test
    public void testSuccessfulRegistrationUsingSelenium() {

        WebDriver driver = new ChromeDriver();

        driver.get("http://localhost:8082/reg");

        driver.findElement(By.id("username")).sendKeys("rahul123");
        driver.findElement(By.id("password")).sendKeys("password123");
        driver.findElement(By.id("confirmPassword")).sendKeys("password123");
        driver.findElement(By.id("fname")).sendKeys("Rahul");
        driver.findElement(By.id("lname")).sendKeys("Sheoran");
        driver.findElement(By.id("email")).sendKeys("rahul@test.com");
        driver.findElement(By.id("dob")).sendKeys("2001-05-10");

        driver.findElement(By.id("registerButton")).click();

        WebElement result = driver.findElement(By.id("result"));

        Assert.assertEquals("Registration successful.", result.getText());

        driver.quit();
    }

    @Test
    public void testPasswordMismatchUsingSelenium() {

        WebDriver driver = new ChromeDriver();

        driver.get("http://localhost:8082/reg");

        driver.findElement(By.id("username")).sendKeys("rahul456");
        driver.findElement(By.id("password")).sendKeys("password123");
        driver.findElement(By.id("confirmPassword")).sendKeys("password456");
        driver.findElement(By.id("fname")).sendKeys("Rahul");
        driver.findElement(By.id("lname")).sendKeys("Sheoran");
        driver.findElement(By.id("email")).sendKeys("rahul2@test.com");
        driver.findElement(By.id("dob")).sendKeys("2001-05-10");

        driver.findElement(By.id("registerButton")).click();

        WebElement result = driver.findElement(By.id("result"));

        Assert.assertEquals(
                "Registration failed: passwords do not match.",
                result.getText());

        driver.quit();
    }
}