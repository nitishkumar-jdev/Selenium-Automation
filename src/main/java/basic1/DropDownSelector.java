package basic1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class DropDownSelector {
    public static void main(String[] args) {

        WebDriver driver= new ChromeDriver();
        driver.get("https://login.wordpress.org/");

        WebElement dropDown= driver.findElement(By.id("language-switcher-locales"));
        Select select = new Select(dropDown);

        select.selectByVisibleText("Eesti");
//        When we select language  value then page is automatically refresh so, we need to again select our WebElement

//        Prints all options values
        select= new Select(driver.findElement(By.id("language-switcher-locales")));
//        We select again because page is refresh
        List<WebElement> optionsValues= select.getOptions();
        System.out.println(optionsValues.size());
        for(WebElement ele: optionsValues){
            System.out.println(ele.getText());
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        driver.quit();

    }
}
