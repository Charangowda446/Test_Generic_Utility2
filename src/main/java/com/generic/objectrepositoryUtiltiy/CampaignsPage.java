package com.generic.objectrepositoryUtiltiy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CampaignsPage {
	
	WebDriver driver;
	public CampaignsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "campaignName")
	private WebElement campaignNameEdt;
	
	@FindBy(name = "campaignStatus")
	private WebElement campaignStatusEdt;
	
	@FindBy(name = "targetSize")
	private WebElement targetSizeEdt;
	
	@FindBy(name = "targetAudience")
	private WebElement targetAudienceEdt;
	
	@FindBy(xpath = "//textarea[@name='description']")
	private WebElement descriptionEdt;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement createCampaignBtn;

	public WebElement getCampaignNameEdt() {
		return campaignNameEdt;
	}

	public WebElement getCampaignStatusEdt() {
		return campaignStatusEdt;
	}

	public WebElement getTargetSizeEdt() {
		return targetSizeEdt;
	}
	
	public WebElement getTargetAudienceEdt() {
		return targetAudienceEdt;
	}
	
	public WebElement getDescriptionEdt() {
		return descriptionEdt;
	}

	public WebElement getCreateCampaignBtn() {
		return createCampaignBtn;
	}
	

	public void campaignsToApp(String name , String status , String size , String audience , String description) {
		
		campaignNameEdt.sendKeys(name);
		campaignStatusEdt.sendKeys(status);
		targetSizeEdt.clear();
		targetSizeEdt.sendKeys(size);
		targetAudienceEdt.sendKeys(audience);
		descriptionEdt.sendKeys(description);
		createCampaignBtn.click();
	}
}
