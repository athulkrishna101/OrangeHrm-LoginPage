package Wait;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement nameBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
		nameBox.sendKeys("alan");
		WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(By.name("start")));
		
		btn.click();
		
		WebElement simpleAlertButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("alertBtn")));
		
		
		simpleAlertButton.click();
		
		
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		
		System.out.println("Alert message :"+alert.getText());
		alert.accept();
	}

}
