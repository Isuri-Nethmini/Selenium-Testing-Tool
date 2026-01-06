import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Task4_ProductSearch {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\INTERWEB\\Downloads\\ChromeDriver\\chromedriver.exe");

        // Open browser maximized
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        WebDriver driver = new ChromeDriver(options);

        // Step 1: Open website
        driver.get("https://automationexercise.com/");
        Thread.sleep(3000);

        // Step 2: Click on 'Products'
        driver.findElement(By.xpath("//a[contains(text(),'Products')]")).click();
        Thread.sleep(3000);

        // Step 3: Enter search query (T-Shirt) and submit
        driver.findElement(By.id("search_product")).sendKeys("T-Shirt");
        driver.findElement(By.id("submit_search")).click();
        Thread.sleep(3000);

        // Step 4: Verify if search results contain 'T-Shirt'
        if (driver.findElements(By.xpath("//p[contains(text(),'T-Shirt')]")).size() > 0) {
            System.out.println("Search Successful! T-Shirt found.");
        } else {
            System.out.println("Search Failed. No results found.");
        }

        // Step 5: Wait before closing browser
        Thread.sleep(5000);
        driver.quit();
    }
}
