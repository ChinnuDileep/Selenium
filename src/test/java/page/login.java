package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class login {
	@FindBy(name="user-name")
	WebElement user;
	@FindBy(id="password")
	WebElement pass;
	@FindBy(id="login-button")
	WebElement log;
	WebDriver d;
	public login(WebDriver d) {
		this.d=d;
		PageFactory.initElements(d,this);
	}
	
	public void values(String Username,String Password)
	
	{
		user.clear();
		user.sendKeys(Username);
		pass.clear();
		pass.sendKeys(Password);
		log.click();
	}

}
