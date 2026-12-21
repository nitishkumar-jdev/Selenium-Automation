package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {
    public static void main(String[] args) {

//        This code select Locator using css

        WebDriver driver= new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

//        select username using tag and id name by cssSelector
        WebElement username= driver.findElement(By.cssSelector("input#user-name"));
        username.sendKeys("standard_user");

//        Select password by tag and attribute name
        WebElement password= driver.findElement(By.cssSelector("input[name=password]"));
        password.sendKeys("secret_sauce");

//        select login button using tag and class name
        WebElement loginButton= driver.findElement(By.cssSelector("input.submit-button"));
        loginButton.click();

//        addToCart product
        String currentWindow= driver.getWindowHandle();
        driver.switchTo().window(currentWindow);

//        add product into cart using button attribute and name value
        WebElement cartButton= driver.findElement(By.cssSelector("button.btn[name=add-to-cart-sauce-labs-bike-light]"));
        cartButton.click();

//        add product into cart using button with substring end with
        driver.findElement(By.cssSelector("button[name$=t-shirt]")).click();




    }
}
