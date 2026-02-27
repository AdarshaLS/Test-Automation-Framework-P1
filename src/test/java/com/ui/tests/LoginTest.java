package com.ui.tests;

import static com.constants.Browser.CHROME;
import static org.testng.Assert.assertEquals;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.ui.pages.HomePage;
import com.ui.pojo.User;
import com.utility.LoggerUtility;

@Listeners(com.ui.listeners.TestListener.class)
public class LoginTest extends TestBase {
	
	HomePage homePage;	
	Logger logger = LoggerUtility.getLogger(this.getClass());
	
//	@BeforeMethod(description="Load HomePage of the website")
//	public void setUp() {
//		logger.info("Load the HomePage of the website");
//		homePage = new HomePage(CHROME);
//	}

//	@Test(description = "Verifies with the valid user is able to login into the application",groups={"e2e","sanity"},dataProviderClass=com.ui.dataproviders.LoginDataProvider.class, dataProvider="LoginTestDataProvider")
//	public void loginTest(User user) {		
//		
//		/*Test Method
//		 * 1. Test script has to be small!!
//		 * 2. You cannot have conditional statements, loops, try catch in your test methods. 
//		 * 3. Test scripts ---> should follow test steps.
//		 * 4. Reduce the use of local variables.
//		 * 5. At least one assertion!!
//		 */					
//		assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmailAddress(),user.getPassword()).getUserName(), "Adarsha S");		
//	}
//	
//	@Test(description = "Verifies with the valid user is able to login into the application",groups={"e2e","sanity"},dataProviderClass=com.ui.dataproviders.LoginDataProvider.class, dataProvider="LoginTestCSVProvider")
//	public void loginCSVTest(User user) {	
	
//		assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmailAddress(),user.getPassword()).getUserName(), "Adarsha S");		
//	}
	
	@Test(description = "Verifies with the valid user is able to login into the application",groups={"e2e","sanity"},dataProviderClass=com.ui.dataproviders.LoginDataProvider.class, dataProvider="LoginTestExcelProvider",
			retryAnalyzer= com.ui.listeners.MyRetryAnalyzer.class)
	public void loginExcelTest(User user) {		
		assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmailAddress(),user.getPassword()).getUserName(), "Adarsha S");		
	}
}
