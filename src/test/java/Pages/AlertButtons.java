package Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AlertButtons {
	WebDriver driver;
	
	public AlertButtons(WebDriver driver) {
		this.driver=driver;
	}
	
			
		public void test1() throws InterruptedException {
	        WebElement simpleAlertBtn = driver.findElement(By.id("alertBtn"));
			
			simpleAlertBtn.click();
			Thread.sleep(3000);
			Alert objAlert = driver.switchTo().alert();
			objAlert.accept();

		}
		public void test2() throws InterruptedException {
	       WebElement cmAlertBtn = driver.findElement(By.id("confirmBtn"));
			
			cmAlertBtn.click();
			Thread.sleep(3000);
			Alert objAlert = driver.switchTo().alert();
			objAlert.accept();

		}
		public void test3() throws InterruptedException {
			
	       WebElement prAlertBtn = driver.findElement(By.id("promptBtn"));
			
			prAlertBtn.click();
			Thread.sleep(3000);
			Alert objAlert = driver.switchTo().alert();
			objAlert.sendKeys("Zoople");
			objAlert.accept();

			
		}

	}


