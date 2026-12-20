package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorLink {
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

//        Till now its reaches on product page, now want to click on a particular product
        String currWindowHandle= driver.getWindowHandle();
        driver.switchTo().window(currWindowHandle);

//        locate Sauce Labs Backpack product
        WebElement productLink= driver.findElement(By.linkText("Sauce Labs Bolt T-Shirt"));
        productLink.click();

    }
}
