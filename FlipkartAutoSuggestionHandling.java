package day1Assignment;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartAutoSuggestionHandling {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");

        // Close login popup
        

        // Enter search text
        driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']"))
              .sendKeys("computers");

        Thread.sleep(2000);

        // Locate auto-suggestion anchor tags
        List<WebElement> suggestions = driver.findElements(
                By.xpath("//span[text()='computer']/parent::div")
        );

        // Iterate and click desired suggestion
        for (WebElement suggestion : suggestions) {
            String text = suggestion.getText();
            System.out.println(text);
       
            if (text.contains("computer monitor")) {
            	Thread.sleep(1000);              
            	suggestion.click();
                break;
            }

        }

        Thread.sleep(3000);
        driver.quit();
    }
}
