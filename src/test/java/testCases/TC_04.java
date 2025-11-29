package testCases;

import org.openqa.selenium.NoSuchElementException;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;

public class TC_04 extends BaseClass{
	@Test
	public void testCase_04() throws InterruptedException
	{
		driver.get(url);
		HomePage hp = new HomePage(driver);
		try
		{
			hp.closeButton();
		}
		catch(NoSuchElementException exp)
		{
			
		}
		hp.searchBox();
		hp.electronicsCategory();
		hp.laptopCategory();
		Thread.sleep(3000);
		//System.out.println(driver.getTitle());
		Assert.assertEquals(driver.getTitle().contains("Laptop"),true);
	}

}
