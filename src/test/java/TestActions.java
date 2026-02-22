import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

public class TestActions {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void selectExtras() {

        driver.get("http://pragmatic.bg/automation/lecture13/Config.html");

        WebElement airBags = driver.findElement(By.xpath("//input[@value='Airbags']"));
        WebElement parkingSensor = driver.findElement(By.xpath("//input[@value='ParkingSensor']"));

        Actions actions = new Actions(driver);
        actions.click(airBags).click(parkingSensor).perform();

        Assert.assertTrue(airBags.isSelected());
        Assert.assertTrue(parkingSensor.isSelected());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
