import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.concurrent.TimeUnit;

public class Task1_OpenWebsite {
    public static void main(String[] args) throws InterruptedException {
        // Set the ChromeDriver path
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\INTERWEB\\Downloads\\ChromeDriver\\chromedriver.exe");

        // Initialize WebDriver
        ChromeOptions options = new ChromeOptions();
        WebDriver driver = new ChromeDriver(options);

        // Open the website
        driver.get("https://automationexercise.com/");
        Thread.sleep(2000); // Wait 2 sec before maximizing

        // Maximize the browser window
        driver.manage().window().maximize();
        Thread.sleep(2000); // Wait to see the maximized effect

        // Print the website title
        System.out.println("Website Title: " + driver.getTitle());

        // Wait 5 seconds before quitting
        Thread.sleep(5000);
        driver.quit();
    }
}
