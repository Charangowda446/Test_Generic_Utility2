package com.generic.objectrepositoryUtiltiy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.generic.webdriverUtility.WebDriverUtility;

public class ContactPage {
	
	WebDriverUtility ws = new WebDriverUtility();
	WebDriver driver;
	public ContactPage(WebDriver driver , WebDriverUtility ws) {
		this.driver = driver;
		this.ws = ws;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "organizationName")
	private WebElement orgNameEdt;
	
	@FindBy(name = "title")
	private WebElement titleEdt;
	
	@FindBy(name = "department")
	private WebElement departmentEdt;
	
	@FindBy(name = "officePhone")
	private WebElement officePhoneEdt;
	
	@FindBy(name = "contactName")
	private WebElement contactNameEdt;
	
	@FindBy(name = "mobile")
	private WebElement mobileEdt;
	
	@FindBy(name = "email")
	private WebElement emailEdt;
	
	@FindBy(xpath = "//*[local-name()='svg' and @data-icon='plus']")
	private WebElement plusBtn;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement submitBtn;
	
	@FindBy(xpath = "//button[text()='Select']")
	private WebElement selectBtn;
	
	public WebElement getOrgNameEdt() {
		return orgNameEdt;
	}

	public WebElement getTitleEdt() {
		return titleEdt;
	}

	public WebElement getDepartmentEdt() {
		return departmentEdt;
	}

	public WebElement getOfficePhoneEdt() {
		return officePhoneEdt;
	}

	public WebElement getContactNameEdt() {
		return contactNameEdt;
	}

	public WebElement getMobileEdt() {
		return mobileEdt;
	}

	public WebElement getEmailEdt() {
		return emailEdt;
	}
	
	public WebElement getPlusBtn() {
		return plusBtn;
	}
	
	public WebElement getSubmitBtn() {
		return submitBtn;
	}
	
	public WebElement getSelectBtn() {
		return selectBtn;
	}
	
	public void contactToApp(String orgName , String title , String dept , String officePhone , String contactName , String mobile , String email) {
		
		orgNameEdt.sendKeys(orgName);
		titleEdt.sendKeys(title);
		departmentEdt.sendKeys(dept);
		officePhoneEdt.sendKeys(officePhone);
		contactNameEdt.sendKeys(contactName);
		mobileEdt.sendKeys(mobile);
		emailEdt.sendKeys(email);
		
		plusBtn.click();
		ws.switchToTabOnURL(driver, "selectCampaign.html");
		selectBtn.click();
		ws.switchToTabOnURL(driver, "create-contact");
		
		submitBtn.click();
	}
	
}