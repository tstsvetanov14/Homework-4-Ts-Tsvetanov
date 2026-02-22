import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestConfig {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void openConfigPage() {

        driver.get("http://pragmatic.bg/automation/lecture13/Config.html");

        Assert.assertEquals(driver.getTitle(), "Build my Car - Configuration");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}