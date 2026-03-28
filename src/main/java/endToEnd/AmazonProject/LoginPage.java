package endToEnd.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	  WebDriver driver;
	  @FindBy(xpath="//input[@name='email']")
	  WebElement username;
		
	  @FindBy(xpath="//span[@id='continue']")
	  WebElement continuebutton;
		
	  @FindBy(xpath="//input[@name='password']")
	  WebElement password;
		
	  @FindBy(xpath="//input[@id='signInSubmit']")
	  WebElement sigin;
		
	  public void enteringUsername()
	  {
		  username.sendKeys("vasu9238@gmail.com");
	  }
	  public void clickContinue()
	  {
		  continuebutton.click();
	  }
	  public void enteringPasspwrd()
	  {
		  password.sendKeys("Vasu@222");
	  }
	  public void clickSiginin()
	  {
		  sigin.click();
	  }
	  public LoginPage(WebDriver driver)
	  {
		  PageFactory.initElements(driver, this);
	  }
	
	
}
