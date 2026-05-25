package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class EmployeeTest extends BaseTest {

    private WebDriverWait wait;

    @BeforeMethod
    public void login() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[name='username']")));
        username.sendKeys("Admin");
        driver.findElement(By.cssSelector("input[name='password']")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        wait.until(ExpectedConditions.urlContains("dashboard"));
    }

    // TC_PIM_001 – Add new employee with valid details
    @Test(priority = 1, description = "TC_PIM_001 - Add new employee with valid details")
    public void addNewEmployee() throws InterruptedException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/pim/addEmployee");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[name='firstName']"))).sendKeys("TestFirst");

        driver.findElement(By.cssSelector("input[name='lastName']")).sendKeys("TestLast");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        Thread.sleep(2000);
        Assert.assertTrue(driver.getCurrentUrl().contains("viewPersonalDetails"),
                "TC_PIM_001 FAILED: Employee not created");
        System.out.println("TC_PIM_001 PASSED: Employee added successfully");
    }

    // TC_PIM_003 – Search employee by name
    @Test(priority = 2, description = "TC_PIM_003 - Search employee by name")
    public void searchEmployeeByName() throws InterruptedException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/pim/viewEmployeeList");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[text()='Employee Name']/following::input[1]"))).sendKeys("Admin");

        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(2000);

        WebElement table = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".oxd-table-body")));
        Assert.assertFalse(table.getText().contains("No Records Found"),
                "TC_PIM_003 FAILED: No results returned for valid employee name");
        System.out.println("TC_PIM_003 PASSED: Employee search returned results");
    }

    // TC_PIM_004 – Search with non-existent name
    @Test(priority = 3, description = "TC_PIM_004 - Search with non-existent name")
    public void searchNonExistentEmployee() throws InterruptedException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/pim/viewEmployeeList");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[text()='Employee Name']/following::input[1]"))).sendKeys("ZZZZNOTEXIST");

        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(2000);

        WebElement noRecords = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'No Records Found')]")));
        Assert.assertTrue(noRecords.isDisplayed(),
                "TC_PIM_004 FAILED: 'No Records Found' not shown for non-existent employee");
        System.out.println("TC_PIM_004 PASSED: No Records Found shown correctly");
    }
}
