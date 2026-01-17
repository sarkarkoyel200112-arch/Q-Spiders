package day2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelfWorkDrropDownHandling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://semantic-ui.com/modules/dropdown.html#dropdown");
		
		driver.findElement(By.xpath("//div[text()='Select Friend']/..//i")).click();
		
		List<WebElement>ele = driver.findElements(By.xpath("//div[text()='Select Friend']/following-sibling::div//div"));
        for(WebElement element : ele) {
        	System.out.println(element.getText());
        	if(element.getText().contains("Stevie")) {
        		Thread.sleep(1000);
        		element.click();
        		
        	}
        }
	}

}
