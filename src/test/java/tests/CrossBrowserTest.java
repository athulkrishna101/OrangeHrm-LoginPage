package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import org.testng.annotations.Test;
import org.testng.annotations.Parameters;

public class CrossBrowserTest {

    WebDriver driver;

    @Test
    @Parameters("browser")
    public void openGoogle(String browser) {

        // Open Chrome
        if (browser.equalsIgnoreCase("chrome")) {

            driver = new ChromeDriver();

        }

        // Open Edge
        else if (browser.equalsIgnoreCase("edge")) {

            driver = new EdgeDriver();

        }

        // Open Google
        driver.get("https://www.google.com");

        // Print Page Title
        System.out.println("Page Title: " + driver.getTitle());

        // Print Current URL
        System.out.println("Current URL: " + driver.getCurrentUrl());

        // Close Browser
        driver.quit();

    }

}