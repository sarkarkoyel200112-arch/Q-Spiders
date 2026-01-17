package day8Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonMobilesearch {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.amazon.in/");

        // Search box
        driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"))
              .sendKeys("Mobiles");

        // Search button
        driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"))
              .click();

        Thread.sleep(3000); // wait for results page

        // Add to Cart button (stable locator)
        driver.findElement(By.xpath("//input[@value='Add to Cart']")).click();
    }
}
