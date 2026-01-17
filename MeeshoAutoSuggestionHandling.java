package day1Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MeeshoAutoSuggestionHandling {

    public static void main(String[] args) throws InterruptedException {

        ChromeOptions options = new ChromeOptions();

        // Bypass automation detection
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("start-maximized");

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.meesho.com/");

        Thread.sleep(4000); // allow full load

        driver.findElement(
            By.xpath("//input[@type='text']")
        ).sendKeys("phone cover");
    }
}
