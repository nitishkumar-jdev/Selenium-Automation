package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class LocatorPartialLink {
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

//        Switch to another link
        String currentWindow= driver.getWindowHandle();
        driver.switchTo().window(currentWindow);

//        click product by full link
        driver.findElement(By.partialLinkText("Bike")).click();

        List<WebElement> listLink= driver.findElements(By.partialLinkText("Sauce"));
        System.out.println(listLink.size());

    }
}
