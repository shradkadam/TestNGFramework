package com.sk.testng.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import com.sk.testng.utils.TestUtil;

public class BaseClass {

	WebDriver driver;
	WebElement email, pass, signin, logout, registerLink;
	Properties prop;
	String tName;
	TestUtil test = new TestUtil();
	
	@BeforeMethod
	public void doSetup() throws IOException {
		prop = test.readProp();
		if(prop.getProperty("browser").equals("chrome")) {
			driver = new ChromeDriver();
		}else if(prop.getProperty("browser").equals("edge")) {
			driver = new EdgeDriver();
		}else {
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.get(prop.getProperty("siteUrl"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));;
	}
	
	@DataProvider
	public Object[][] loginData() throws IOException{
		return test.readData("Sheet1");
	}
	
	@AfterSuite
	public void tearDown() {
		driver.close();;;
	}
}
