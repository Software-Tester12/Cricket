package TestCases;


import org.testng.annotations.Test;

import PageObject.Action;
import Utilities.Base;

public class TC_Login extends Base{
	@Test
	public void first() {
		Action obj = new Action(driver);
		
		obj.entername();
		obj.enterpassword();
		obj.submit();
	}

}
