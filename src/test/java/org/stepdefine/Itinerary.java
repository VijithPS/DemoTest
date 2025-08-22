package org.stepdefine;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.runner.BaseClass;

import io.cucumber.java.en.*;

public class Itinerary extends BaseClass {
	
	public Itinerary() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(name="my_itinerary") private WebElement myiti; 
	
	@Then("user clicks My Itinerary")
	public void user_clicks_my_itinerary() {
		myiti.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		List<WebElement> tableRow = driver.findElements(By.xpath("//table[@class='login']/tbody/tr/td/table/tbody/tr"));
		for (int i = 2; i < tableRow.size(); i++) {
		List<WebElement> datarow = driver.findElements(By.xpath("//table[@class='login']/tbody/tr/td/table/tbody/tr["+i+"]"));
		System.out.println(datarow.size());
		List<WebElement> datacol = driver.findElements(By.xpath("//table[@class='login']/tbody/tr/td/table/tbody/tr["+i+"]/td"));
		for(int j=0;j<datacol.size();j++) {
			List<WebElement> datacols = driver.findElements(By.xpath("//table[@class='login']/tbody/tr/td/table/tbody/tr["+i+"]/td["+j+"]"));
			System.out.println(datacols.size());
			if(datacol.get(j).getText().contains("jaya")) {
			System.out.print(datacol.get(j).getText());
			}
		}
		}
	}
}
