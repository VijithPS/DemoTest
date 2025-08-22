package org.stepdefine;

import java.io.IOException;

import org.excelutil.ExcelRead;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.runner.BaseClass;


import io.cucumber.java.en.*;

public class LoginPage extends BaseClass {
	
	public LoginPage() {
		PageFactory.initElements(driver,this);
    }

	@FindBy(id="username")
	private WebElement username;
	//String userid="vijithviji";
	
	@FindBy(name="password")
	private WebElement password;
	//String pass="U3X2RG";
	
	@FindBy(xpath="//input[@class='login_button']")
	private WebElement login;
	
	@FindBy(xpath="//td[contains(text(),'Welcome to Adactin Group of Hotels')]")
	private WebElement welcome;

	@Given("User launch the application using given URL")
	public void user_navigates_to_the_page() {
	    driver.get("https://adactinhotelapp.com/"); 
	}
	

	@When("user enters the username And user enters the password")
	public void user_enters_the_username_and_user_enters_the_password() throws IOException {
		String[][] loginData = ExcelRead.getExcelData();
	    String userid = loginData[0][0];
	    String pass = loginData[0][1];

	    username.sendKeys(userid);
	    password.sendKeys(pass);
	}
	
	@When("user clicks the login button")
	public void user_clicks_the_login_button() {
	    login.click();
	}
	
	@Then("home page is displayed")
	public void home_page_is_displayed() {
//	    String actual = welcome.getText();
//	    String expected = "Welcome to Adactin Group of Hotels";
//	    System.out.println(actual);
//	    Assert.assertEquals(actual, expected, "Not logged in");
	}
}