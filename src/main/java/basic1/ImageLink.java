package basic1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ImageLink {
    public static void main(String[] args) {

        WebDriver driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.opencart.com/index.php?route=common/home");

        WebElement imgLink= driver
                .findElement(By.xpath("//img[@title='OpenCart - Open Source Shopping Cart Solution']"));
        imgLink.click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.quit();

    }
}
