import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SauceDemoLoginTest {

    // Helper method to run a login test
    public static void runLoginTest(String username, String password, String expectedError) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        driver.get("https://www.saucedemo.com/");

        // Locate elements
        WebElement user = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
        WebElement pass = driver.findElement(By.id("password"));
        WebElement btn = driver.findElement(By.id("login-button"));

        // Enter credentials
        user.sendKeys(username);
        pass.sendKeys(password);
        btn.click();

        // Check results
        if (expectedError.isEmpty()) {
            // Valid login: check URL
            try {
                wait.until(ExpectedConditions.urlContains("/inventory.html"));
                System.out.println("✅ Valid Login Passed");
            } catch (Exception e) {
                System.out.println("❌ Valid Login Failed");
            }
        } else {
            // Invalid or empty login: check error message
            try {
                WebElement err = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3[data-test='error']")));
                if (err.getText().toLowerCase().contains(expectedError.toLowerCase())) {
                    System.out.println("✅ " + (username.isEmpty() ? "Empty Fields Test" : "Invalid Login Test") + " Passed");
                } else {
                    System.out.println("❌ " + (username.isEmpty() ? "Empty Fields Test" : "Invalid Login Test") + " Failed");
                }
            } catch (Exception e) {
                System.out.println("❌ " + (username.isEmpty() ? "Empty Fields Test" : "Invalid Login Test") + " Failed - Error not found");
            }
        }

        driver.quit();
    }

    public static void main(String[] args) {
        // 1️⃣ Valid login
        runLoginTest("standard_user", "secret_sauce", "");

        // 2️⃣ Invalid login
        runLoginTest("invalid_user", "wrong_pass", "username and password do not match any user");

        // 3️⃣ Empty fields login
        runLoginTest("", "", "username is required");
    }
}
