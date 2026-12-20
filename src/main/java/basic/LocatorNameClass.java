package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorNameClass {
    public static void main(String[] args) {

        WebDriver driver= new ChromeDriver();

//        Open source Demo page
        driver.get("https://www.saucedemo.com/");

        // locate username by id
        WebElement userName= driver.findElement(By.id("user-name"));
        userName.sendKeys("standard_user");

//        locate password by name
        WebElement password= driver.findElement(By.name("password"));
        password.sendKeys("secret_sauce");

//        locate login button by class
        WebElement loginButton= driver.findElement(By.className("submit-button"));
        loginButton.click();

    }
}
