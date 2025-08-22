package org.stepdefine;



import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.runner.BaseClass;

import io.cucumber.java.en.*;

public class UserDetails extends BaseClass {
	
	public UserDetails() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="first_name") private WebElement firstname; String fstname = "jaya";
	@FindBy(name="last_name") private WebElement lastname; String lstname = "rohin";
	@FindBy(name="address") private WebElement address; String addrss = "no 3, anna street, kodambakkam, chennai";
	@FindBy(name="cc_num") private WebElement ccnum; String creditcardnum = "1234432189088908";
	@FindBy(name="cc_type") private WebElement cctype; String credittype = "VISA";
	@FindBy(name="cc_exp_month") private WebElement ccexpmon; String ccmonexp = "March";
	@FindBy(name="cc_exp_year") private WebElement ccexpyear; String ccyrexp = "2026";
	@FindBy(name="cc_cvv") private WebElement cccvv; String cvv = "872";
	@FindBy(name="book_now") private WebElement search;
	

	@When("user enters first name")
	public void user_enters_first_name() {
		firstname.sendKeys(fstname);
	}

	@When("user enters last name")
	public void user_enters_last_name() {
		lastname.sendKeys(lstname);
	}
	@When("user enters address")
	public void user_enters_address() {
		address.sendKeys(addrss);
	}
	@When("user enters credit card number")
	public void user_enters_credit_card_number() {
		ccnum.sendKeys(creditcardnum);
	}
	@When("user enters the credit card type")
	public void user_enters_the_credit_card_type() {
		slt = new Select(cctype);
		slt.selectByVisibleText(credittype);
	}
	@When("user enters credit card expiry month")
	public void user_enters_credit_card_expiry_month() {
		slt = new Select(ccexpmon);
		slt.selectByVisibleText(ccmonexp);
	}

	@When("user enters credit card expiry year")
	public void user_enters_credit_card_expiry_year() {
		slt = new Select(ccexpyear);
		slt.selectByVisibleText(ccyrexp);

	}
	@When("user enters credit card CVV")
	public void user_enters_credit_card_cvv() {
		cccvv.sendKeys(cvv);

	}
	@Then("user clicks the book now button")
	public void user_clicks_the_book_now_button() {
		search.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
}
