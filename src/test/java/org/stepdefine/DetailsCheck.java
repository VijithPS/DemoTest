package org.stepdefine;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.runner.BaseClass;
import org.testng.Assert;

import io.cucumber.java.en.*;

public class DetailsCheck extends BaseClass {
	
	public DetailsCheck() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="radiobutton_0") private WebElement checkbox;
	@FindBy(id="continue") private WebElement contnue;
	@FindBy(xpath="//td[contains(text(),'Book A Hotel ')]") private WebElement selecthotel; 
		
	@When("user clicks the checkbox")
	public void user_clicks_the_checkbox() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    act = new Actions(driver);
	    act.moveToElement(checkbox).perform();
	    checkbox.click();
	}
	@Then("user clicks continue")
	public void user_clicks_continue() {
		contnue.click();
	    String actual = selecthotel.getText().trim();
	    String expected = "Book A Hotel";
	    Assert.assertEquals(actual, expected, "checked successfully");
		System.out.println("page passed");
	}
}
