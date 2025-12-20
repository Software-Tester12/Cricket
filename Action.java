package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Action {
	
      WebDriver driver;
      public Action(WebDriver rdriver) 
      {
    	  driver = rdriver;
    	  PageFactory.initElements(driver,this);
      }
      
      @FindBy(xpath="//input[@id='user-name']")
      WebElement txtname;
      
      @FindBy(xpath="//input[@id='password']")
      WebElement txtpassword;
      
      @FindBy(xpath="//input[@id='login-button']")
      WebElement txtlogin;
      
      public void entername() 
      {
    	  txtname.sendKeys("standard_user");
      }
	
      public void enterpassword() {
    	  txtpassword.sendKeys("secret_sauce");
      }
      
      public void submit()
      {
    	txtlogin.click();  
      }
}
