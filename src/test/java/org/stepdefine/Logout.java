package org.stepdefine;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.runner.BaseClass;

import io.cucumber.java.en.*;

public class Logout extends BaseClass{
	
	public Logout() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@name=\"logout\"]") private WebElement logout;
	@Then("user clicks logout")
	public void user_clicks_logout() {
	   logout.click();
	   System.out.println("Booking was done sucessfully");
	}
}
