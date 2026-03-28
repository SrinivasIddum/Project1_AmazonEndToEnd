package endToEnd.AmazonProject;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage 
{
	WebDriver driver;
	@FindBy (xpath="//span[text()='Hello, sign in']")
	private WebElement accountAndList;
	
	@FindBy(xpath = "//span[text()='Sign in']")
	private WebElement signIn;
	
	@FindBy(xpath = "//span[text()='Sign Out']")
	private WebElement signOut;
	
	@FindBy(id = "twotabsearchtextbox")
	private WebElement searchtextbox;
	
	public void hoverOverOnAccountAndList(WebDriver driver)
	{
		Actions act= new Actions(driver);
		act.moveToElement(accountAndList).perform();
	}
	public void clickSignin()
	{
		signIn.click();
	}
	public void searchProduct()
	{
		searchtextbox.sendKeys("shoe"+Keys.ENTER);
	}
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void clickSignOut()
	{
		signIn.click();
	}

}
