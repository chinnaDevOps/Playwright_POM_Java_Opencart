package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;

public class LoginPageTest extends BaseTest {
	
	@Test(priority = 1)
	public void loginPageNavigationTest() {
		
		loginPage = homePage.navigateToLoginPage();
		String actualPageTitle = loginPage.getLoginPageTitle();
		
		System.out.println("Page act title : "+actualPageTitle);
		Assert.assertEquals(actualPageTitle, AppConstants.LOGIN_PAGE_TITLE);	
		
	}
	
	@Test(priority = 2)
	public void forgotPwdLinkExistTest() {
		
		Assert.assertTrue(loginPage.isForgotPwdLinksExist());
		
	}
	
	@Test(priority = 3)
	public void appLoginTest() {
		Assert.assertTrue(loginPage.doLogin(prop.getProperty("userName").trim(),
				                   prop.getProperty("password").trim()));
	}

}
