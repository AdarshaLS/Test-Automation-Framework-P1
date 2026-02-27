package com.ui.tests;

import static com.constants.Browser.EDGE;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.ui.pages.HomePage;
import com.utility.LoggerUtility;
import com.utility.BrowserUtility;
import com.utility.LambdaTestUtility;

public class TestBase {
	
	protected HomePage homePage;	
	Logger logger = LoggerUtility.getLogger(this.getClass());
	private boolean isLambdaTest;
	
	
	@Parameters({"browser","isLambdaTest","isHeadless"})
	@BeforeMethod(description="Load the Homepage of the website")
	public void setup(@Optional("chrome")String browser,
					  @Optional("false")boolean isLambdaTest,
					  @Optional("true")boolean isHeadless,
					  ITestResult result) {
		this.isLambdaTest=isLambdaTest;
		WebDriver lambdaDriver;
		if(isLambdaTest) {
			lambdaDriver=LambdaTestUtility.intializeLambdaTestSession(browser, result.getMethod().getMethodName());
			homePage = new HomePage(lambdaDriver);
		}else {
			//Running the test on local machine!!!
			logger.info("Load the Homepage of the website");
			homePage = new HomePage(browser.valueOf(browser.toUpperCase()),isHeadless);
		}
		
	}
	
	public BrowserUtility getInstance() {
		return homePage;
	}
	
	@AfterMethod(description="Tear Down the browser")
	public void tearDown() {
		
		if(isLambdaTest) {
			LambdaTestUtility.quitSession(); //quit or close the borwser seeion on cloud
		}else {
		homePage.quit(); //local
		}
	}

}
