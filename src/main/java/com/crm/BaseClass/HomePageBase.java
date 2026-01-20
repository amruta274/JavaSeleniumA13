package com.crm.BaseClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.FileUtility.ReadFromProperty;
import com.crm.fileUtility.ReadFromProperties;
import com.crm.pom.Homepagepom;
import com.crm.pom.Loginpom;

public class HomePageBase {
	public static WebDriver driver=null;
	
	
	@BeforeClass
	public void preCondition() throws InterruptedException, IOException {

		 String browser=ReadFromProperty.readProperty("browser");
		 String url=ReadFromProperty.readProperty("url");
		
		
	
		if (browser.equalsIgnoreCase("chrome")) { //equalsIgnorecase ignore the upercase letters 
			driver=new ChromeDriver();
		}
		else if (browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
		else if (browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		
	
		driver.manage().window().maximize();
           driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		
	}
	@BeforeMethod
	public  void login() throws IOException {
		
		String username=ReadFromProperty.readProperty("username");
		String password=ReadFromProperty.readProperty("password");
		Loginpom log=new Loginpom(driver);
		log.username().sendKeys(username);
		log.password().sendKeys(password);
		log.loginButton().click();
	}
@AfterMethod
public  void logout() {
               Homepagepom home=new Homepagepom(driver);
               home.profileicon().click();
               home.logout().click();
}
@AfterClass
public void postcondition() throws InterruptedException {
	Thread.sleep(2000);
	driver.quit();
}
	
}
