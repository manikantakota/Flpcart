package testCases;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import utilities.ReadConfig;

public class BaseClass {
	ReadConfig read = new ReadConfig();
	public String url = read.url();
	public String cpath = read.cpath();
	public String fpath = read.fpath();
	public static WebDriver driver;
	@Parameters("browser")
    @BeforeMethod()
    public void setup(String br) throws InterruptedException
    {
		if(br.equals("chrome"))
		{
			System.setProperty("webdriver.chrome.driver",read.cpath());
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			//ngdriver = new NgWebDriver((JavascriptExecutor) driver);
		}
		if(br.equals("firefox"))
		{
			System.setProperty("webdriver.gecko.driver",read.fpath());
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
		}
        
    }
	@AfterMethod()
	public void tearDown()
	{
		//driver.quit();
	}
     public String getScreenshot(String testCaseName,WebDriver driver) throws IOException 
    {
        
        TakesScreenshot ts= (TakesScreenshot)driver;
        File source =ts.getScreenshotAs(OutputType.FILE);
        File file= new File(System.getProperty("user.dir")    + "\\reports\\"+ testCaseName +".png");
           FileUtils.copyFile(source, file);
        
        return System.getProperty("user.dir")    + "\\reports\\"+ testCaseName +".png";
    }
}


