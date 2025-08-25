package Bankofamerica.BOA;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ProductPurchase {
    public static void main(String[] args) throws InterruptedException {
    	
//    	Initilation the browser
        WebDriver driver = new ChromeDriver(); 
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
//      Navigate to the website page/get tittle
        driver.get("https://www.bankofamericastore.com/");
        String Title = driver.getTitle();
        System.out.println("Tittle : " + Title);
        
//      Accept cookie
        WebElement acceptCookie = driver.findElement(By.xpath("//button[contains(text(),'Accept Cookies')]"));
        Thread.sleep(2000);
        acceptCookie.click();
        System.out.println("Cookies has been Accepeted ");
        Thread.sleep(2000);
        
        Actions ac=new Actions(driver);
        
//      Hover on New Features
        WebElement feature = driver.findElement(By.xpath("//span[contains(text(),'Featured')]"));
        ac.moveToElement(feature).perform();
        System.out.println("Clicked on New Features Option sucessfully");
        Thread.sleep(2000);
        
//      click on new arrival options
        WebElement newArrival = driver.findElement(By.xpath("//span[contains(text(),'New arrivals')]"));
        newArrival.click();
        System.out.println("Clicked on New arrival Option sucessfully");
        Thread.sleep(2000);
        
//      Scroll up till new arrival
        WebElement scrolldown = driver.findElement(By.xpath("//span[contains(text(),'New Arrivals')]"));
        JavascriptExecutor js =(JavascriptExecutor)driver;
        js.executeScript("arguments[0].scrollIntoView(true)", scrolldown);
        System.out.println("Page has been scroll down sucessfully");
        Thread.sleep(3000);
        
//      Click on priceRange
        WebElement price = driver.findElement(By.xpath("//h3[contains(@class,'filter-options-title-wrapper')]"));
        price.click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[contains(@data-opt-path,'price=10-20')]")).click();
        System.out.println("Clicked on Price & Price Range selected");
        Thread.sleep(2000);
        
//      Click on Colour
        WebElement colour = driver.findElement(By.xpath("//span[contains(text(),'Color')]"));
        colour.click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//li[contains(@id,'wp_ln_attr_93_186')]")).click();
        System.out.println("Clicked on colour option & Colour selected");
        Thread.sleep(2000);
        
//      Click on Pre Order
        driver.findElement(By.xpath("//a[contains(@data-item-page,'1')]")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("product-addtocart-button")).click();
        System.out.println("Product has been ordered sucessfully");
        Thread.sleep(4000);
        
//      CheckOut
        driver.findElement(By.xpath("//button[contains(@id,'top-cart-btn-checkout')]")).click();
        
        
//      close browser
        driver.quit();
    }
}
