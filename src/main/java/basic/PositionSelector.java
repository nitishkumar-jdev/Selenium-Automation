package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PositionSelector {
    public static void main(String[] args) throws Exception {

        WebDriver driver= new ChromeDriver();
        driver.get("https://only-testing-blog.blogspot.com/2014/09/temp.html");

        WebElement secondText= driver.findElement(By.xpath("//input[@type='text'][position()=1]"));
        secondText.sendKeys("Second Text Box");

        WebElement lastText= driver.findElement(By.xpath("//input[@type='text'][last()]"));
        lastText.sendKeys("Last Text Box");


        Thread.sleep(4000);
        driver.quit();

    }
}
