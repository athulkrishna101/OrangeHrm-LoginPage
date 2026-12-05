package BrokenLink;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinkClass {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		int count =0;
		for(WebElement link:links) {
			String url = link.getAttribute("href");
			if(url!=null) {
				
				URL linkURL = new URL(url);
				HttpURLConnection con = (HttpURLConnection)linkURL.openConnection();
				int status = con.getResponseCode();
				if(status>=400) {
					System.out.println(url+"" +status);
					count++;
					
				}
				con.disconnect();
			
			
			
		}
			
			
		}
		
		
		

	}

}
