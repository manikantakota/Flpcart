package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;

public class TC_06 extends BaseClass{
	@Test
	public void testCase_06() throws InterruptedException
	{
		driver.get(url);
		HomePage hp = new HomePage(driver);
		hp.searchBox();
		hp.sortByPrice();
		Thread.sleep(2000);
		WebElement result1 = driver.findElement(By.xpath("//*[@id='container']/div/div[3]/div[1]/div[2]/div[2]/div/div/div/a/div[3]/div[2]/div[1]/div[1]/div[1]"));
		String str1= result1.getText();
		str1 = str1.replace("₹","").replace(",", "").trim();
		int price1 = Integer.parseInt(str1);
	//	System.out.println(price1);
		int prePrice = price1;
		//System.out.println(prePrice);
		for(int i=3;i<=25;i++)
		{
			String xpath = "//*[@id=\"container\"]/div/div[3]/div[1]/div[2]/div["+ i +"]/div/div/div/a/div[2]/div[2]/div[1]/div[1]/div[1]";
			WebElement price = driver.findElement(By.xpath(xpath));
			String str2 = price.getText();
			str2 = str2.replace("₹", "").replace(",", "").trim();
			int currentPrice = Integer.parseInt(str2);
			//System.out.println(currentPrice);
			if(currentPrice >= price1)
			{
				if(prePrice<=currentPrice)
				{
					Assert.assertTrue(true);
					prePrice = currentPrice;
					//System.out.println(prePrice);
				}
				else
				{
				Assert.assertTrue(false);
				}
			}
			else
			break;
		}
	}

}
