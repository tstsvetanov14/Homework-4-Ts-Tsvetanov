import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestLogin {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://auto.pragmatic.bg/manage/");
    }

    @Test
    public void WebLogin() {

        WebElement usernameField = driver.findElement(By.id("input-username"));
        usernameField.sendKeys("admin");

        WebElement passwordField = driver.findElement(By.id("input-password"));
        passwordField.sendKeys("parola123!");

        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
        loginButton.click();

        WebElement dashboardHeader = driver.findElement(By.tagName("h1"));
        Assert.assertTrue(dashboardHeader.isDisplayed(),
                "Dashboard seen"
        );
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
