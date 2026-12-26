package basic1;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class RadioButtonCount {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.udyamregistration.gov.in/Udyam_Login.aspx");

        List<WebElement> elementList = driver.findElements(By.xpath("//input[@type='radio']"));
        System.out.println("Total Radio Button on Page: " + elementList.size());

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.quit();

    }
}
