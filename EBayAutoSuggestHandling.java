package day1Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EBayAutoSuggestHandling {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.ebay.com/");

        // Enter search text
        driver.findElement(By.id("gh-ac")).sendKeys("iphone");
        Thread.sleep(2000);

        // Locate auto-suggestion list items
        List<WebElement> suggestions = driver.findElements(
                By.xpath("//span[@class='suggestion']")
        );

        // Iterate and click required suggestion
        for (WebElement suggestion : suggestions) {
            String text = suggestion.getText();
            System.out.println(text);

            if (text.contains("iphone 16 pro max")) {
                suggestion.click();
                break;
            }
        }

        Thread.sleep(3000);
        driver.quit();
    }
}
