package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectByClassNameID {
    public static void main(String[] args) throws Exception{

        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://www.saucedemo.com/");

        WebElement userName, password, loginButton;
        userName= driver.findElement(By.id("user-name"));
        password= driver.findElement(By.name("password"));
        loginButton= driver.findElement(By.className("submit-button"));

        userName.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        loginButton.click();

        Thread.sleep(3000);
        driver.quit();

    }
}
