import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestDropDown {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://auto.pragmatic.bg/manage/");
    }

    @Test
    public void verifyAllOrderStatusValues() {

        driver.findElement(By.id("input-username")).sendKeys("admin");
        driver.findElement(By.id("input-password")).sendKeys("parola123!");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        driver.findElement(By.id("menu-sale")).click();
        driver.findElement(By.linkText("Orders")).click();

        WebElement dropdown = driver.findElement(By.id("input-order-status"));
        Select select = new Select(dropdown);

        List<WebElement> options = select.getOptions();
        List<String> actualValues = new ArrayList<>();

        for (WebElement option : options) {
            actualValues.add(option.getText().trim());
        }

        Assert.assertEquals(actualValues.getFirst(), "", "Blank row");

        List<String> actualWithoutFirst = actualValues.subList(1, actualValues.size());

        List<String> expectedValues = Arrays.asList(
                "Missing Orders",
                "Canceled",
                "Canceled Reversal",
                "Chargeback",
                "Complete",
                "Denied",
                "Expired",
                "Failed",
                "Pending",
                "Processed",
                "Processing",
                "Refunded",
                "Reversed",
                "Shipped",
                "Voided"
        );

        Assert.assertEquals(actualWithoutFirst, expectedValues, "Dropdown values mismatch");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
