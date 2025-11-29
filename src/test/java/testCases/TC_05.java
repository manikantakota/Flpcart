package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;

public class TC_05 extends BaseClass{
	@Test
	public void testCase_05() throws InterruptedException
	{
		driver.get(url);
		HomePage hp = new HomePage(driver);
		hp.searchBox();
		hp.filterCategoryBrand();
		hp.brandOptionHp();
		Thread.sleep(3000);
		for(int i=2;i<=25;i++)
		{
			String xpath = "//*[@id='container']/div/div[3]/div/div[2]/div[" +i+ "]/div/div/div/a";
			WebElement filterResult = driver.findElement(By.xpath(xpath));
		//	System.out.println(filterResult.getAttribute("href"));
			Assert.assertEquals(filterResult.getAttribute("href").contains("hp"), true);
		}
	}

}
