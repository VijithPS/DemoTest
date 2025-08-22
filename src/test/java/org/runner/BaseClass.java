package org.runner;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;


public class BaseClass {
	public static WebDriver driver;
	public static Select slt;
	public static Actions act;
    public static void launchBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
}

