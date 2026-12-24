package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class DropDownSelect {
    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.opencart.com/index.php?route=account/register");

        WebElement element = driver.findElement(By.id("input-country"));
        Select dropDown = new Select(element);

//        select by visible text
//        dropDown.selectByVisibleText("Angola");

//        select by value
        dropDown.selectByValue("11");

//        check can we select multiple dropdown at a time
        System.out.println("Select Multiple Dropdown: " + dropDown.isMultiple());

//        Get all options value
        List<WebElement> allOptionsElements = dropDown.getOptions();
        System.out.println("Total Countries: "+allOptionsElements.size());
        for (WebElement ele : allOptionsElements) {
            System.out.println(ele.getText());
        }
        Thread.sleep(2000);
        driver.quit();

    }
}
