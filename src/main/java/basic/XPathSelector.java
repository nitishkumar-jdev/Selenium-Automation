package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathSelector {
    public static void main(String[] args) {

        WebDriver driver= new ChromeDriver();

//        Open source Demo page
        driver.get("https://www.saucedemo.com/");

//      Select username using xpath
        driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");

//        select password
//        driver.findElement(By.xpath("//*[@id='password'][@name='password']")).sendKeys("secret_sauce");

//        Select using contains method
//        driver.findElement(By.xpath("//input[contains(@id,'password')]")).sendKeys("secret_sauce");

//        select with starts-with method
        driver.findElement(By.xpath("//input[starts-with(@id,'password')]")).sendKeys("secret_sauce");

//        select login button
        driver.findElement(By.xpath("//input[@id='login-button']")).click();

    }
}
