package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;

public class TC_01 extends BaseClass {
	
	@Test
	public void testCase_01() throws Exception 
	{
		driver.get(url);
		HomePage hp = new HomePage(driver);
		hp.searchBox();
		Assert.assertEquals(hp.searchResult(), "laptop");
		
		
		
	}
}