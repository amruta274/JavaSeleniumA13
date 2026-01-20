package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Adminpom {

	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement addbutton;
	
	@FindBy(xpath = "//div[@class='oxd-select-text-input']")
	private WebElement userrole;
	
	@FindBy(xpath = "(//div[@class='oxd-select-text-input'])[2]")
	private WebElement status;
	
	@FindBy(xpath = "//input[@type='password']")
	private WebElement password;
	
	@FindBy(xpath = "(//input[@type='password'])[2]")
	private WebElement confirm_password;
	
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement username;
	
	@FindBy(xpath = "//div[@class='oxd-autocomplete-text-input oxd-autocomplete-text-input--active']")
	private WebElement employee_name;
	
	@FindBy(xpath = "//button[@type='submit' and text()=' Save ']")
	private WebElement save;
	
	public Adminpom(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement addbutton() {
		return addbutton;
	}
	
	public WebElement userrole() {
		return userrole;
	}
	public WebElement status() {
		return status;
	}
	
	public WebElement password() {
		return password;
	}
	
	public WebElement confirm_password() {
		return confirm_password;
	}
	
	public WebElement username() {
		return username;
	}
	
	public WebElement employee_name() {
		return employee_name;
	}
	
	public WebElement save() {
		return save;
	}
	
	
}
