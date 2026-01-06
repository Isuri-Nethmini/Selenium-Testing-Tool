import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Task2_UserRegistration {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\INTERWEB\\Downloads\\ChromeDriver\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        WebDriver driver = new ChromeDriver(options);

        // Step 1: Open website and maximize
        driver.get("https://automationexercise.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        // Step 2: Click 'Signup / Login'
        driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
        Thread.sleep(3000);

        // Step 3: Enter Name and Email for registration
        driver.findElement(By.name("name")).sendKeys("Fiery Ice5");
        driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("testuserfieryice5@example.com");
        driver.findElement(By.xpath("//button[contains(text(),'Signup')]")).click();
        Thread.sleep(3000);

        // Step 4: Fill Registration Form (compulsory fields)
        driver.findElement(By.id("id_gender1")).click(); // Select 'Mr.'
        driver.findElement(By.id("password")).sendKeys("TestPassword123"); // Password

        // Step 5: Fill Date of Birth
        driver.findElement(By.id("days")).sendKeys("10");
        driver.findElement(By.id("months")).sendKeys("March");
        driver.findElement(By.id("years")).sendKeys("1995");

        // Step 6: Fill Address and Contact Details
        driver.findElement(By.id("first_name")).sendKeys("Fiery");
        driver.findElement(By.id("last_name")).sendKeys("Ice5");
        driver.findElement(By.id("address1")).sendKeys("123 Sample Street");
        driver.findElement(By.id("country")).sendKeys("United States");
        driver.findElement(By.id("state")).sendKeys("California");
        driver.findElement(By.id("city")).sendKeys("Los Angeles");
        driver.findElement(By.id("zipcode")).sendKeys("90001");
        driver.findElement(By.id("mobile_number")).sendKeys("1234567890");

        // Step 7: Click 'Create Account'
        driver.findElement(By.xpath("//button[contains(text(),'Create Account')]")).click();
        Thread.sleep(1000);

        // Step 8: Verify Success Message
        if (driver.findElement(By.xpath("//b[contains(text(),'Account Created!')]")).isDisplayed()) {
            System.out.println("Registration Successful!");
        } else {
            System.out.println("Registration Failed.");
        }

        // Step 9: Wait before closing
        Thread.sleep(5000);
        driver.quit();
    }
}
