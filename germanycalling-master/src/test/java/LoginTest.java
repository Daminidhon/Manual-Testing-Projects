import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import static java.lang.Thread.sleep;


public class LoginTest {
    public static ChromeOptions options = new ChromeOptions();
    public static WebDriver driver;

    @BeforeTest
    void setup() {
        System.setProperty("webdriver.chrome.driver", "/Users/deores/IdeaProjects/cucumber/germanycalling/src/test/resources/chromedriver");
        driver = new ChromeDriver(options);
    }

    @AfterTest
    void cleanup() {
        driver.close();
    }

    /**
     * Test to check successful login
     */
    @Test
    public void SuccessfullLOgin() {
        driver.get("https://app.germanyiscalling.com/common/login/");
        driver.findElement(By.id("username")).sendKeys("damini.dhondge@gmail.com");
        driver.findElement(By.id("password")).sendKeys("Damini@123");
        // triggering submit button using cssSelector
        driver.findElement(By.cssSelector("[type='submit']")).click();
        try {
            sleep(1000); // adding a delay before verification in case network request takes time
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        // verify that homepage was displayed
        driver.findElement(By.xpath("//*[@id=\"menu\"]/li[1]/a/span")).isDisplayed();
    }

    /**
     * Test to check un-successful login and error message for wrong password
     */
    @Test
    public void unSuccessfullLoginDueToIncorrectPassword() {
        driver = new ChromeDriver(options);
        driver.get("https://app.germanyiscalling.com/common/login/");
        driver.findElement(By.id("username")).sendKeys("damini.dhondge@gmail.com");
        driver.findElement(By.id("password")).sendKeys("Damini@3"); //providing incorrect input
        // triggering submit button using cssSelector
        driver.findElement(By.cssSelector("[type='submit']")).click();
        driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div/div/form/div[3]/ul")).isDisplayed();
        driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div/div/form/div[3]/ul")).getText().contains("Please enter a correct username and password. Note that both fields may be case-sensitive");
    }

    /**
     * Test to check un-successful login and error message for wrong username
     */
    @Test
    public void unSuccessfullLoginDueToIncorrectUsername() {
        driver.get("https://app.germanyiscalling.com/common/login/");
        driver.findElement(By.id("username")).sendKeys("damx.dhondge@gmail.com");
        driver.findElement(By.id("password")).sendKeys("Damini@123"); //providing incorrect input
        // triggering submit button using cssSelector
        driver.findElement(By.cssSelector("[type='submit']")).click();
        driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div/div/form/div[3]/ul")).isDisplayed();
        driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div/div/form/div[3]/ul")).getText().contains("Please enter a correct username and password. Note that both fields may be case-sensitive");
    }
}

