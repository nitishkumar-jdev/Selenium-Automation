package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PositionLastSelector {
    public static void main(String[] args) {

        WebDriver driver= new ChromeDriver();
        driver.get("https://only-testing-blog.blogspot.com/2014/09/temp.html");

//        select using position selector
        WebElement divText= driver.findElement(By.xpath("//input[@type='text'][position()=2]"));
        divText.sendKeys("Second Text Box");

//        Select last text box using last
        WebElement lastDivText= driver.findElement(By.xpath("//input[@type='text'][last()]"));
        lastDivText.sendKeys("Last Text Box");


    }
}
