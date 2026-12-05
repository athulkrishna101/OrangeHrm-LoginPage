package TestingPackage;

import org.testng.annotations.Test;

import Base.BaseClass;
import Pages.AlertButtons;

public class AlertTest extends BaseClass{
	
	@Test
	void Alertt() throws InterruptedException {
		
		AlertButtons obj = new AlertButtons(driver);
		
		obj.test1();
		obj.test2();
		obj.test3();
		
	}
	
	

}
