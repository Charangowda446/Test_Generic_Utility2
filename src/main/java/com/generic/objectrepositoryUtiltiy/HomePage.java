package com.generic.objectrepositoryUtiltiy;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.generic.webdriverUtility.WebDriverUtility;

public class HomePage {
	
	WebDriver driver;
	WebDriverUtility ws;
	
	public HomePage(WebDriver driver , WebDriverUtility ws) {
		this.driver = driver;
		this.ws = ws;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[text()='Create Campaign']")
	private WebElement createBtn;
	
	@FindBy(xpath = "//*[@id=\"navbarNav\"]/div/div/div[1]")
	private WebElement userLogo;
	
	@FindBy(linkText = "Contacts")
	private WebElement contactLink;
	
	@FindBy(xpath = "//span[text()='Create Contact']")
	private WebElement createContactBtn;

	@FindBy(xpath = "//*[@id=\"navbarNav\"]/div/div/div[2]/div[3]")
	private WebElement logoutBtn;
	
	@FindBy(xpath = "//a[@class='delete']")
	private WebElement deleteBtn;
	
	@FindBy(xpath = "//input[@value='Delete']")
	private WebElement deletePopup;
	
	@FindBy(xpath = "//div[contains(@class,'Toastify__toast-body')]")
	private WebElement msg;
	
	public WebElement getMsg() {
		return msg;
	}

	public WebElement getDeletePopup() {
		return deletePopup;
	}

	public WebElement getDeleteBtn() {
		return deleteBtn;
	}

	public WebElement getCreateBtn() {
		return createBtn;
	}
	
	public WebElement getUserLogo() {
		return userLogo;
	}
	
	public WebElement getContactLink() {
		return contactLink;
	}

	public WebElement getCreateContactBtn() {
		return createContactBtn;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}
	
	
	public void logoutToApp() throws Throwable {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(userLogo));
		ws.mouseMoveOnElement(driver, userLogo);
		logoutBtn.click();
		
	}
	
	
	

}

