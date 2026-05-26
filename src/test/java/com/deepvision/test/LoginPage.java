package com.deepvision.test;

import Com.deepvision.base.BaseClass;

public class LoginPage extends BaseClass{
	
	@org.testng.annotations.Test
	public void Test() {
		
		String title =driver.getTitle();
		assert title.equals("DeepVision"):"Test Failed-Title Not matching";
		System.out.println(title);
		
	}
	

}