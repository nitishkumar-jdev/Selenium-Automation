package basic1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class BrokenLink {
    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
//        Maximize browser
        driver.manage().window().maximize();
//        wait 10 second
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        driver.get("http://www.deadlinkcity.com/");
        List<WebElement> elementList = driver.findElements(By.tagName("a"));
        System.out.println("Total Link: " + elementList.size());

        int brokenLinkCnt = 0;
        for (WebElement element : elementList) {
            String url = element.getAttribute("href");
            URL urlLink= new URL(url);
            HttpURLConnection huc = (HttpURLConnection) urlLink.openConnection();
            huc.setRequestMethod("HEAD");
            huc.connect();

            if (huc.getResponseCode() >= 400) {
                System.out.println("Broken Link: " + url);
                brokenLinkCnt++;
            }
        }

        System.out.println("Total Broken Link: " + brokenLinkCnt);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.quit();
    }
}
