package org.hooks;

import org.runner.BaseClass;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseClass {

    @Before
    public void setup() {
        launchBrowser(); // this initializes the static driver
    }

	  @After public void tearDown() { 
		  if (driver != null) { 
			  driver.quit(); 
			  } 
		  }	 
}
