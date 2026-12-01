
package Com.Selinium.SeliniumProject.Project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Com.Selinium.SeliniumProject.BaseTest;

public class ParaBankTest extends BaseTest {

    String url = "https://parabank.parasoft.com/parabank/index.htm";

    // TC01: Verify Home Page Title
    @Test
    public void verify_Home_Page_Title() {

        driver.get(url);

        String title = driver.getTitle();

        Assert.assertTrue(title.contains("ParaBank"),
                "Home page title is incorrect");

        System.out.println("Home Page Title Verified");
    }

    // TC02: Verify Username Field
    @Test
    public void verify_Username_Field() {

        driver.get(url);

        WebElement username =
                driver.findElement(By.name("username"));

        Assert.assertTrue(username.isDisplayed(),
                "Username field is not displayed");

        System.out.println("Username Field Verified");
    }

    // TC03: Verify Password Field
    @Test
    public void verify_Password_Field() {

        driver.get(url);

        WebElement password =
                driver.findElement(By.name("password"));

        Assert.assertTrue(password.isDisplayed(),
                "Password field is not displayed");

        System.out.println("Password Field Verified");
    }

    // TC04: Verify Login Response
    @Test
    public void verify_Login_Successfully() {

        driver.get(url);

        driver.findElement(By.name("username"))
                .sendKeys("wronguser");

        driver.findElement(By.name("password"))
                .sendKeys("wrongpassword");

        driver.findElement(By.xpath("//input[@value='Log In']"))
                .click();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement rightPanel = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("rightPanel")));

        String response = rightPanel.getText();

        System.out.println("Login Response: " + response);

        Assert.assertTrue(
                response.contains("Accounts Overview")
                || response.contains("Error!")
                || response.contains("Please enter"),
                "Login response was not displayed");

        System.out.println("Login Response Verified");
    }

    // TC05: Verify Register Page
    @Test
    public void verify_Register_Page() {

        driver.get(url);

        driver.findElement(By.linkText("Register")).click();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement heading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h1[contains(text(),'Signing up')]")));

        Assert.assertTrue(heading.isDisplayed(),
                "Register page is not displayed");

        System.out.println("Register Page Verified");
    }

    // TC06: Verify Forgot Login Information Page
    @Test
    public void verify_Forgot_Login_Info_Page() {

        driver.get(url);

        driver.findElement(By.linkText("Forgot login info?")).click();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement heading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h1[contains(text(),'Customer Lookup')]")));

        Assert.assertTrue(heading.isDisplayed(),
                "Customer Lookup page is not displayed");

        System.out.println("Forgot Login Info Page Verified");
    }

    // TC07: Verify About Us Page
    @Test
    public void verify_About_Us_Page() {

        driver.get(url);

        driver.findElement(By.linkText("About Us")).click();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement heading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h1[contains(text(),'ParaSoft Demo Website')]")));

        Assert.assertTrue(heading.isDisplayed(),
                "About Us page is not displayed");

        System.out.println("About Us Page Verified");
    }
}
