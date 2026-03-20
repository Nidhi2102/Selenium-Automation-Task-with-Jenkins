import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.io.File;

public class SymbiosisRegistration {
    public static void main(String[] args) {
        
        // 1. Setup Chrome Options for Jenkins (Headless Mode)
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless"); 
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            // 2. Locate index.html dynamically in the current folder
            File htmlFile = new File("index.html");
            String filePath = "file:///" + htmlFile.getAbsolutePath();
            System.out.println("Opening: " + filePath);
            driver.get(filePath);
            
            driver.manage().window().maximize();

            // 3. Fill Name and Email
            WebElement nameField = driver.findElement(By.id("name"));
            slowType(nameField, "Nidhi Mangtani");

            WebElement emailField = driver.findElement(By.id("email"));
            slowType(emailField, "nidhi@gmail.com");

            // 4. Fill Mobile Number
            WebElement mobileField = driver.findElement(By.id("mobile"));
            slowType(mobileField, "9325245534");

            // 5. Select Department
            Select department = new Select(driver.findElement(By.id("course")));
            department.selectByVisibleText("Computer Science");

            // 6. Select Gender
            driver.findElement(By.xpath("//input[@value='Female']")).click();

            // 7. Enter Feedback (Min 10 words)
            WebElement feedbackField = driver.findElement(By.id("feedback"));
            String feedbackText = "The faculty members are very supportive and the campus environment is excellent for learning.";
            slowType(feedbackField, feedbackText);

            // 8. Submit Form
            System.out.println("Submitting form...");
            driver.findElement(By.className("btn-register")).click();

            // 9. Wait for Success Modal
            WebElement successModal = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("successModal"))
            );

            if (successModal.isDisplayed()) {
                System.out.println("TEST SUCCESS: Registration Popup is visible.");
                driver.findElement(By.className("btn-done")).click();
            }

        } catch (Exception e) {
            System.out.println("TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }

    private static void slowType(WebElement element, String text) throws InterruptedException {
        for (char c : text.toCharArray()) {
            element.sendKeys(String.valueOf(c));
            Thread.sleep(50); 
        }
    }
}