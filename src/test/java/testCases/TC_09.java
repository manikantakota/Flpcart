package testCases;

import java.util.ArrayList;

import org.openqa.selenium.NoSuchElementException;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;

public class TC_09 extends BaseClass {
	@Test
	public void testCase_09()
	{
		driver.get(url);
		HomePage hp = new HomePage(driver);
		try
		{
			hp.closeButton();
		}
		catch(NoSuchElementException exp)
		{}
		hp.searchBox();
		hp.result1();
		ArrayList<String> windowHandles = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(windowHandles.get(1));
		hp.ratingAndReview();
		Assert.assertEquals(hp.ratingandReviewHeading(), true);
	}

}
