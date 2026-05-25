package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    // TC_LGN_001 – Valid login with correct credentials
    @Test(priority = 1, description = "TC_LGN_001 - Valid login with correct credentials")
    public void validLogin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[name='username']")));
        username.sendKeys("Admin");

        driver.findElement(By.cssSelector("input[name='password']")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        wait.until(ExpectedConditions.urlContains("dashboard"));
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"),
                "TC_LGN_001 FAILED: Dashboard not loaded after valid login");
        System.out.println("TC_LGN_001 PASSED: Valid login successful");
    }

    // TC_LGN_002 – Login with incorrect password
    @Test(priority = 2, description = "TC_LGN_002 - Login with incorrect password")
    public void invalidPassword() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[name='username']")));
        username.sendKeys("Admin");

        driver.findElement(By.cssSelector("input[name='password']")).sendKeys("wrongpassword");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".oxd-alert-content-text")));
        Assert.assertTrue(errorMsg.getText().contains("Invalid credentials"),
                "TC_LGN_002 FAILED: Error message not displayed");
        System.out.println("TC_LGN_002 PASSED: Error message shown for invalid credentials");
    }

    // TC_LGN_003 – Login with empty username
    @Test(priority = 3, description = "TC_LGN_003 - Login with empty username")
    public void emptyUsername() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[name='username']")));

        driver.findElement(By.cssSelector("input[name='password']")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".oxd-input-field-error-message")));
        Assert.assertEquals(error.getText(), "Required",
                "TC_LGN_003 FAILED: Validation message not shown for empty username");
        System.out.println("TC_LGN_003 PASSED: Validation error shown for empty username");
    }

    // TC_LGN_004 – Login with empty password
    @Test(priority = 4, description = "TC_LGN_004 - Login with empty password")
    public void emptyPassword() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[name='username']")));
        username.sendKeys("Admin");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".oxd-input-field-error-message")));
        Assert.assertEquals(error.getText(), "Required",
                "TC_LGN_004 FAILED: Validation message not shown for empty password");
        System.out.println("TC_LGN_004 PASSED: Validation error shown for empty password");
    }

    // TC_LGN_008 – Successful logout
    @Test(priority = 5, description = "TC_LGN_008 - Successful logout")
    public void successfulLogout() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // First log in
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[name='username']")));
        username.sendKeys("Admin");
        driver.findElement(By.cssSelector("input[name='password']")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        wait.until(ExpectedConditions.urlContains("dashboard"));

        // Then logout
        driver.findElement(By.cssSelector(".oxd-userdropdown-tab")).click();
        Thread.sleep(500);
        driver.findElement(By.xpath("//a[text()='Logout']")).click();

        wait.until(ExpectedConditions.urlContains("auth/login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("auth/login"),
                "TC_LGN_008 FAILED: Not redirected to login page after logout");
        System.out.println("TC_LGN_008 PASSED: Logout successful");
    }
}
