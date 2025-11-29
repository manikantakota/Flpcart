package testCases;

import java.util.ArrayList;

import org.openqa.selenium.NoSuchElementException;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;

public class TC_03 extends BaseClass{
	@Test
	public void testCase_03() throws Exception
	{
		driver.get(url);
		HomePage hp = new HomePage(driver);
		hp.searchBox();
		hp.result1();
		ArrayList<String> windowhandles = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(windowhandles.get(1));
		hp.addToCart();
		String addedProductName = hp.addedProductName();
		hp.logo();
		try
		{
		hp.closeButton();
		}
		catch(NoSuchElementException exp)
		{
			
		}
		hp.cartIcon();
		Assert.assertEquals(addedProductName, hp.cartProductName());
	}
}
