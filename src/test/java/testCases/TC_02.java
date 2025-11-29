package testCases;

import java.util.ArrayList;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;

public class TC_02 extends BaseClass{
@Test
public void testCase_02() throws Exception
{
	driver.get(url);
	HomePage hp = new HomePage(driver);
	hp.searchBox();
	hp.result1();
	ArrayList<String> windowhandles = new ArrayList<String>(driver.getWindowHandles());
	driver.switchTo().window(windowhandles.get(1));
	hp.addToCart();
	Thread.sleep(2000);
	Assert.assertEquals(hp.cart(), "1");
}
}
