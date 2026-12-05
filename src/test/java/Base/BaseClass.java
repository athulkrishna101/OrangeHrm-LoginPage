package Base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import Utils.ConfigReader;


public class BaseClass {
	public  WebDriver driver;
	@BeforeMethod
	public void setup() throws IOException {
		//this is for opening the webpage
		ConfigReader d = new ConfigReader(); 
		
		driver =  new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(d.getProperties("url"));
		
		
		
		
	}
	
	//@AfterMethod
	//public void teardown() {
		
	//	driver.quit();
	//}

}
