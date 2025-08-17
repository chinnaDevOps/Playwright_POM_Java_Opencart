package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class HomePage {
	
	private Page page;

	// 1. String Locator - OR
	
	private String search = "input[name='search']";
	private String searchIcon = "div#search button";
	private String searchPageHeader = "div#content h1";
	private String loginlink = "a:text('Login')";
	private String myAccount = "a[title='My Account']";
	
	//2. page constructor
	
	public HomePage(Page page) {
		this.page = page;
	}
	
	// 3. page actions / methods
	public String getHomePageTitle() {
		String title = page.title();
		System.out.println("page title : "+ title);
		return title;
	}
	
	public String getHomePageURL() {
		String url = page.url();
		System.out.println("url : "+ url);
		return url;
	}
	
	public String doSearch(String productName) {
		
		page.fill(search, productName);
		page.click(searchIcon);
		String pageHeader = page.textContent(searchPageHeader);
		System.out.println("search page "+ pageHeader);
		return pageHeader;
	}
	
	public LoginPage navigateToLoginPage() {
		page.click(myAccount);
		page.click(loginlink);
		return new LoginPage(page);
	}
}
