package page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkout {
	@FindBy(name="firstName")
	WebElement First;
	@FindBy(name="lastName")
	WebElement Last;
	@FindBy(name="postalCode")
	WebElement Zip;
	@FindBy(name="continue")
	WebElement contin;
	@FindBy(name="finish")
	WebElement fini;
	@FindBy(xpath="//*[@id=\"react-burger-menu-btn\"]")
	WebElement sc;
	@FindBy(xpath="//*[@id=\"logout_sidebar_link\"]")
	WebElement logout;
	WebDriver d;
	public Checkout(WebDriver d) {
		this.d=d;
		PageFactory.initElements(d,this);
	}
	
	public void values(String Firstname,String Lastname,String Zipcode) 
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		First.sendKeys(Firstname);
		Last.sendKeys(Lastname);
		Zip.sendKeys(Zipcode);
		contin.click();
		fini.click();
		sc.click();
		logout.click();
	}
	

}
