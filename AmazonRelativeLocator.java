package day8Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class AmazonRelativeLocator {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // 1️⃣ Navigate to Amazon
        driver.get("https://www.amazon.in/");

        WebElement ref = driver.findElement(By.linkText("Hello, sign in"));
        
        driver.findElement(RelativeLocator.with(By.tagName("a")).toRightOf(ref)).click();
    }
}
