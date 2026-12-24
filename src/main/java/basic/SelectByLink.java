package basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class SelectByLink {
    public static void main(String[] args) throws Exception{

        WebDriver driver= new ChromeDriver();
        driver.navigate().to("https://www.saucedemo.com");
        WebElement userName, password, loginButton;

        userName= driver.findElement(By.cssSelector("input#user-name"));
        password= driver.findElement(By.cssSelector("input[name='password']"));
        loginButton= driver.findElement(By.cssSelector("input.submit-button"));

        userName.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        loginButton.click();

        String currentWindow= driver.getWindowHandle();
        driver.switchTo().window(currentWindow);

        driver.findElement(By.linkText("Sauce Labs Backpack")).click();
        Thread.sleep(5000);
        driver.navigate().back();
        driver.findElement(By.partialLinkText("Jacket")).click();

        Thread.sleep(4000);
        driver.quit();

    }
}
