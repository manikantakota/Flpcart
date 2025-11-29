package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	WebDriver ldriver;
	public HomePage(WebDriver rdriver)
	{
		ldriver = rdriver;
		PageFactory.initElements(rdriver, this);
	}
	@FindBy(name="q")
	WebElement searchBox;
	public void searchBox()
	{
		searchBox.sendKeys("laptop"+Keys.ENTER);;
	}
	@FindBy(xpath="//div[@class='WOvzF4']/span/span")
	WebElement searchResult;
	public String searchResult()
	{
		return searchResult.getText();
	}
	@FindBy(xpath="//div[@class='DOjaWF YJG4Cf col-12-12']/following::div[1]/div/div/div/a")
	WebElement result1;
	public void result1()
	{
		result1.click();
	}
	@FindBy(xpath="/html/body/div[1]/div/div[3]/div[1]/div[1]/div[2]/div/ul/li[1]/button")
	WebElement addToCart;
	public void addToCart()
	{
		((JavascriptExecutor) ldriver).executeScript("arguments[0].scrollIntoView(true);", addToCart);
		addToCart.click();
	}
	@FindBy(xpath="//*[@id='container']/div/div[2]/div/div/div[1]/div/div[2]/div/div[1]/div[1]/div[1]/a")
	WebElement addedProductName;
	public String addedProductName()
	{
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(addedProductName));
		String name = addedProductName.getText();
		return name;
	}
	@FindBy(xpath="//*[@id=\"container\"]/div/div[2]/div/div/div[1]/div/div[2]/div/div[3]/div[1]/div/div/input")
	WebElement cart;
	public String cart()
	{
		((JavascriptExecutor) ldriver).executeScript("arguments[0].scrollIntoView(true);", cart);
		String ca=  cart.getAttribute("value");
		return ca;
	}
	@FindBy(xpath="//a/img[@title='Flipkart']")
	WebElement logo;
	public void logo()
	{
		logo.click();
	}
	@FindBy(xpath="//a[@title='Cart'][text()='Cart']")
	WebElement cartIcon;
	public void cartIcon()
	{
		cartIcon.click();	
	}
	@FindBy(xpath="//*[@id='container']/div/div[2]/div/div/div[1]/div/div[2]/div/div[1]/div[1]/div[1]/a")
	WebElement cartProductClick;
	public void cartProductClick()
	{
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(cartProductClick));
		cartProductClick.click();
	}
	@FindBy(xpath="//*[@id='container']/div/div[2]/div/div/div[1]/div/div[2]/div/div[1]/div[1]/div[1]/a")
	WebElement cartProductName;
	public String cartProductName()
	{
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(cartProductName));
		String name = cartProductName.getText();
		return name;
	}
	@FindBy(xpath="//span[text()='✕'][@role='button']")
	WebElement closeButton;
	public void closeButton()
	{
		closeButton.click();
	}
	@FindBy(xpath="//span[text()='Electronics']")
	WebElement electronicsCategory;
	public void electronicsCategory()
	{
		electronicsCategory.click();
	}
	@FindBy(xpath="//a[@title='Laptops']")
	WebElement laptopCategory;
	public void laptopCategory()
	{
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(laptopCategory));
		laptopCategory.click();
	}
	@FindBy(xpath="//div[text()='Brand']")
	WebElement brand;
	public void filterCategoryBrand()
	{
		brand.click();
	}
	@FindBy(xpath="//div[@class='bs1+1t']/div[@title='HP']")
	WebElement brandOptionHp;
	public void brandOptionHp()
	{
		brandOptionHp.click();
	}
	@FindBy(xpath="//div[text()='Price -- Low to High']")
	WebElement sortByPrice;
	public void sortByPrice()
	{
		sortByPrice.click();
	}
	@FindBy(xpath="//span[@class='Wphh3N']/span/span[3]")
	WebElement ratingAndReview;
	public void ratingAndReview()
	{
		ratingAndReview.click();
	}
	@FindBy(xpath="//div[text()='Ratings & Reviews']")
	WebElement ratingandReviewHeading;
	public boolean ratingandReviewHeading()
	{
		return ratingandReviewHeading.isDisplayed();
	}
	@FindBy(className="+7E521")
	WebElement addToWishList;
	public void addToWishList()
	{
		addToWishList.click();
	}
	@FindBy(xpath="//div[text()='Please login for wishlisting a product']")
	WebElement wishListAlert;
	public boolean wishListAlert()
	{
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(wishListAlert));
		return wishListAlert.isDisplayed();
	}
}
