package endToEnd.AmazonProject;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListnersLogic;
import utility.RetryLogic;

@Listeners(ListnersLogic.class)
public class TestCase4_LoginAddToCart extends BaseClass
{
	@Test(retryAnalyzer=RetryLogic.class)
	public void withValidCredentails()
	{
		HomePage homepage=new HomePage(driver);
		homepage.hoverOverOnAccountAndList(driver);
		homepage.clickSignin();
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enteringUsername();
		loginpage.clickContinue();
		loginpage.enteringPasspwrd();
		loginpage.clickSiginin();
		homepage.searchProduct();
		
		SearchResultPage searchPage = new SearchResultPage(driver);
		searchPage.clicking1stProduct();
		
		ProductPage productpage = new ProductPage(driver);
		productpage.addingProductToCart(driver);
	}
}
