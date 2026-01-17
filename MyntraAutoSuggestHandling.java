package day1Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyntraAutoSuggestHandling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        driver.get("https://www.myntra.com/");
        
        driver.findElement(By.xpath("//input[@class='desktop-searchBar']")).sendKeys("tshirt");
        
        Thread.sleep(3000);
        
        List<WebElement> eleList = driver.findElements(By.className("desktop-suggestion"));
        
        Thread.sleep(1000);
        
        for(WebElement elementList : eleList) {
        	
        	if(elementList.getText().contains("Tshirts For Blazers")) {
        		elementList.click();
        		break;
        	}
        }
        Thread.sleep(1000);
        driver.quit();
	}

}
