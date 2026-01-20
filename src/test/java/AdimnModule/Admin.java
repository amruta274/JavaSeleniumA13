package AdimnModule;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.crm.BaseClass.HomePageBase;
import com.crm.FileUtility.ReadFromExcel;
import com.crm.javaUtility.GeneratDynamicData;
import com.crm.pom.Adminpom;
import com.crm.pom.Homepagepom;

public class Admin extends HomePageBase {

	@Test
	public void tc_0020() throws InterruptedException, EncryptedDocumentException, IOException {
		Homepagepom home=new Homepagepom(driver);
		home.admin().click();
		Adminpom admin=new Adminpom(driver);
		Actions act=new Actions(driver);
		act.click(admin.userrole()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();//press keyboard 1time down button and enter
		act.click(admin.status()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		String password=ReadFromExcel.single("Sheet1",1,2); //row and colom always start 0
		String empName=ReadFromExcel.single("Sheet1",1,3);
		admin.employee_name().sendKeys(empName);
		Thread.sleep(2000);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		String username=GeneratDynamicData.dynamicName(ReadFromExcel.single("Sheet1",1,4));
		System.out.println(username);
		admin.username().sendKeys(username);
		admin.confirm_password().sendKeys(password);
		admin.save().click();
		List<WebElement> adminuser = driver.findElements(By.xpath("//div[text()='"+username+"']"));
		assertTrue(adminuser.size()>0,"Adimn is not created");
		Reporter.log("Admin is created successfully....",true);
		
	}
}
