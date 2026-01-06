import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Task3_UserLogin {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\INTERWEB\\Downloads\\ChromeDriver\\chromedriver.exe");

        // Open browser maximized
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        WebDriver driver = new ChromeDriver(options);

        // Step 1: Open website
        driver.get("https://automationexercise.com/");
        Thread.sleep(3000);

        // Step 2: Click 'Signup / Login'
        driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
        Thread.sleep(3000);

        // Step 3: Enter login credentials
        driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("testuserfieryice1@example.com");
        driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("TestPassword123");
        driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
        Thread.sleep(5000);

        // Step 4: Verify successful login by checking the URL
        String expectedURL = "https://automationexercise.com/";  // Homepage URL after login
        String actualURL = driver.getCurrentUrl();

        if (actualURL.equals(expectedURL)) {
            System.out.println("Login Successful! Redirected to homepage.");
        } else {
            System.out.println("Login Failed or incorrect redirection. Current URL: " + actualURL);
        }

        // Step 5: Wait before closing browser
        Thread.sleep(5000);
        driver.quit();
    }
}
