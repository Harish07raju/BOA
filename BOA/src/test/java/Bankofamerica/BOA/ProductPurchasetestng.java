package Bankofamerica.BOA;

	import java.time.Duration;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.interactions.Actions;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.Test;

	public class ProductPurchasetestng{
	    WebDriver driver;

	    @BeforeMethod
	    public void launchBrowser() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get("https://www.bankofamericastore.com/");
	        System.out.println("Browser launched and navigated to site.");
	    }

	    public void acceptCookies() throws InterruptedException {
	        WebElement acceptCookie = driver.findElement(By.xpath("//button[contains(text(),'Accept Cookies')]"));
	        acceptCookie.click();
	        System.out.println("Cookies accepted.");
	        Thread.sleep(2000);
	    }

	    public void navigateToNewArrivals() throws InterruptedException {
	        Actions ac = new Actions(driver);
	        WebElement feature = driver.findElement(By.xpath("//span[contains(text(),'Featured')]"));
	        ac.moveToElement(feature).perform();
	        Thread.sleep(2000);

	        WebElement newArrival = driver.findElement(By.xpath("//span[contains(text(),'New arrivals')]"));
	        newArrival.click();
	        Thread.sleep(2000);

	        WebElement scrolldown = driver.findElement(By.xpath("//span[contains(text(),'New Arrivals')]"));
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("arguments[0].scrollIntoView(true)", scrolldown);
	        System.out.println("Navigated to New Arrivals.");
	        Thread.sleep(2000);
	    }

	    public void selectPriceRange(String rangeDataOptPath) throws InterruptedException {
	        WebElement price = driver.findElement(By.xpath("//h3[contains(@class,'filter-options-title-wrapper') and contains(text(),'Price')]"));
	        price.click();
	        Thread.sleep(1000);

	        WebElement priceRange = driver.findElement(By.xpath("//a[contains(@data-opt-path,'" + rangeDataOptPath + "')]"));
	        priceRange.click();
	        System.out.println("Selected price range: " + rangeDataOptPath);
	        Thread.sleep(1000);
	    }

	    public void selectColor(String colorId) throws InterruptedException {
	        WebElement colour = driver.findElement(By.xpath("//span[contains(text(),'Color')]"));
	        colour.click();
	        Thread.sleep(1000);

	        WebElement colorOption = driver.findElement(By.xpath("//li[contains(@id,'" + colorId + "')]"));
	        colorOption.click();
	        System.out.println("Selected color: " + colorId);
	        Thread.sleep(1000);
	    }

	    public void selectProductAndOrder() throws InterruptedException {
	        driver.findElement(By.xpath("//a[contains(@data-item-page,'1')]")).click();
	        Thread.sleep(2000);

	        driver.findElement(By.id("product-addtocart-button")).click();
	        System.out.println("Product ordered successfully.");
	        Thread.sleep(2000);
	    }

	    @Test
	    public void testProductPurchase() throws InterruptedException {
	        acceptCookies();
	        navigateToNewArrivals();
	        selectPriceRange("price=10-20");
	        selectColor("wp_ln_attr_93_186");
	        selectProductAndOrder();
	    }

	    @AfterMethod
	    public void closeBrowser() {
	        driver.quit();
	        System.out.println("Browser closed.");
	    }
	}
