package Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Practice {
	
	WebDriver driver;
	public Practice(WebDriver driver) {
		this.driver=driver;
	}
	public void test() {
		WebElement dropDown = driver.findElement(By.id("country"));
		Select drp = new Select(dropDown);
		drp.selectByIndex(1);
		
			}
	public void test1() {
		
		WebElement dropDown = driver.findElement(By.id("animals"));
		
		Select drp = new Select(dropDown);
		
		drp.selectByIndex(2);
	}
	public void test3() {
		WebElement dropDown = driver.findElement(By.id("colors"));
		
		Select drp = new Select(dropDown);
		
		drp.selectByIndex(3);
	}
	
}
