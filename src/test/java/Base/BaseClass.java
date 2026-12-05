package Base;

<<<<<<< HEAD
=======
import java.io.IOException;
import java.time.Duration;

>>>>>>> b6b0c71bae326d94c72f91b5f338954e8ddd2e60
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

<<<<<<< HEAD
public class BaseClass {
	
	public WebDriver driver;
	@BeforeMethod
	public void setup() {
	  driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		
	}
	@AfterMethod
	public void tearDown() {
	//	driver.quit();
	}
=======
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
>>>>>>> b6b0c71bae326d94c72f91b5f338954e8ddd2e60

}
