package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Product_to_cart {
	@FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-bolt-t-shirt\"]")
	WebElement pd2;
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")
	WebElement sele;
	
	WebDriver d;
	public Product_to_cart(WebDriver d) {
		this.d=d;
		PageFactory.initElements(d,this);
	}
	
	
	public String title()
	{
		return d.getPageSource();
		
	}
	public boolean button()
	{
	return pd2.isEnabled();
	}
	//public void sort() throws InterruptedException 
//	{
//		Select sort=new Select(sele);
//		sort.selectByVisibleText("Price (low to high)");
//		Thread.sleep(2000);

//	}
	public void productvalues() throws InterruptedException
	{
		
		Thread.sleep(2000);
		List<WebElement> products = d.findElements(By.className("btn_inventory"));

	    for(WebElement p : products)
	    {
	        p.click();
	    }
	
	}


}
