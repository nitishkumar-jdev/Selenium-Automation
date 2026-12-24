package basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class SelectByCss {
    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        WebElement userName, password, loginButton;

        userName= driver.findElement(By.cssSelector("input#user-name"));
        password= driver.findElement(By.cssSelector("input[name='password']"));
        loginButton= driver.findElement(By.cssSelector("input.submit-button"));

        userName.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        loginButton.click();

        Thread.sleep(3000);
        driver.quit();

    }
}
