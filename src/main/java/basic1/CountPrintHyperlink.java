package basic1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class CountPrintHyperlink {
    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.calculator.net/");

//        driver.findElement(By.linkText("sign in")).click();
        List<WebElement> linkElements = driver.findElements(By.tagName("a"));
        System.out.println(linkElements.size());

//        Print all link
        for(WebElement ele: linkElements){
            System.out.println(ele.getText());
        }

        driver.quit();

    }
}
