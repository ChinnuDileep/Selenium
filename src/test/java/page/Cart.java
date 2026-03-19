package page;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart {
	WebDriver d;
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
	WebElement cart;
	@FindBy(id="checkout")
	WebElement Checkout;
	public Cart(WebDriver d) {
		this.d=d;
		PageFactory.initElements(d,this);
	}
		
		public void values1() throws InterruptedException
		{
			Thread.sleep(2000);
			cart.click();
			String p=d.getPageSource();
			if(p.contains("Your Cart"))
			{
				System.out.println("Your Cart: Present");
			}
			else
			{
				System.out.println("Your Cart: Absent");

			}
			Thread.sleep(2000);
		//	JavascriptExecutor js = (JavascriptExecutor) d;
		//  js.executeScript("window.scrollBy(0, 800)");
			Checkout.click();
			
		}
		
	
	

}
