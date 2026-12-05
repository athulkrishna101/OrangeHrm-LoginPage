package TestingPackage;

import org.testng.annotations.Test;

import Base.BaseClass;
import Pages.Practice;

public class PageTest extends BaseClass{
	@Test
	void run() throws InterruptedException {
		Practice practice  = new Practice(driver);
		practice.test();
		practice.test1();
		practice.test3();
		
	}

}
