package com.ui.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest00 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver(); //Launch of Browser window !! browser session is created!!		
		driver.get("https://automationpractice.techwithjatin.com/");		
		//Maximize browser window
		driver.manage().window().maximize();
		
		By signInLinkLocator = By.xpath("//a[contains(text(),'Sign in')]");
		WebElement signInLinkWebElement = driver.findElement(signInLinkLocator);//Find Element
		signInLinkWebElement.click();
		
		By emailTextBoxLocator = By.id("email");
		WebElement emailTextBoxWebElement=driver.findElement(emailTextBoxLocator);
		emailTextBoxWebElement.sendKeys("kefey49924@hopesx.com");
		
		By passwordTextBoxLocator = By.id("passwd");
		WebElement passwordTextBoxWebElement=driver.findElement(passwordTextBoxLocator);
		passwordTextBoxWebElement.sendKeys("Passingword");
		
		By submitLoginButtonLocator = By.id("SubmitLogin");
		WebElement submitLoginButtonWebElement=driver.findElement(submitLoginButtonLocator );
		submitLoginButtonWebElement.click();

	}

}
