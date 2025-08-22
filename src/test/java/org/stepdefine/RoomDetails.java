package org.stepdefine;

import java.time.Duration;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.runner.BaseClass;
import org.testng.Assert;

import io.cucumber.java.en.*;

public class RoomDetails extends BaseClass {
	Select slt;
	 public RoomDetails() {
		 PageFactory.initElements(driver,this);
	    }
	
	@FindBy(name="location") private WebElement locatn; String hotellocation = "Brisbane";
	@FindBy(name="hotels") private WebElement hotel; String hotelname = "Hotel Hervey";
	@FindBy(name="room_type") private WebElement roomtype; String roomtyp = "Double"; 
	@FindBy(name="room_nos") private WebElement roomnos; String roomcount = "2 - Two";
	@FindBy(name="datepick_in") private WebElement checkindate; String checkin = "04/08/2025";
	@FindBy(name="datepick_out") private WebElement checkoutdate; String checkout = "06/08/2025";
	@FindBy(name="adult_room") private WebElement adultnos; String adultcount = "2 - Two";
	@FindBy(name="child_room") private WebElement childnos; String childcount = "0 - None";
	@FindBy(xpath="//input[@name='Submit']") private WebElement search;
	@FindBy(xpath="//td[contains(text(),'Select Hotel ')]") private WebElement selecthotel;
	
	@When("user selects the location")
	public void user_selects_the_location() {
		slt = new Select(locatn);
		slt.selectByVisibleText(hotellocation);
	}
	@When("user selects the hotel")
	public void user_selects_the_hotel() {
		slt = new Select(hotel);
		slt.selectByVisibleText(hotelname);
	    
	}
	@When("user selects the room type")
	public void user_selects_the_room_type() {
		slt = new Select(roomtype);
		slt.selectByVisibleText(roomtyp);
	    
	}
	@When("user selects the number of rooms")
	public void user_selects_the_number_of_rooms() {
		slt = new Select(roomnos);
		slt.selectByVisibleText(roomcount);
	}
	@When("user selects the check-in date")
	public void user_selects_the_check_in_date() {
	    checkindate.sendKeys(checkin);
	}
	@When("user selects the check-out date")
	public void user_selects_the_check_out_date() {
	    checkoutdate.sendKeys(checkout); 
	}
	@When("user selects the adults count")
	public void user_selects_the_adults_count() {
		slt = new Select(adultnos);
		slt.selectByVisibleText(adultcount);
	    
	}
	@When("user selects the child count")
	public void user_selects_the_child_count() {
		slt = new Select(childnos);
		slt.selectByVisibleText(childcount);
	    
	}
	@Then("user clicks the search button")
	public void user_clicks_the_search_button() {
	    search.click();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    String actual = selecthotel.getText().trim();
	    String expected = "Select Hotel";
	    Assert.assertEquals(actual, expected, "details filled successfully");
	    System.out.println("room details entered");
	}
}