package test;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import Base.baseSwag;
import page.Product_to_cart;

public class Product_test extends baseSwag
{
	@Test
	public void test() throws InterruptedException
	{
		test=report.createTest("Product page");

		
	Product_to_cart ob= new Product_to_cart(d);
	String t=ob.title();
	boolean s=t.contains("Swag Labs");

	if(s==true)
	{
		System.out.println("Contains Swag Labs");
	}
	else
	{
		System.out.println("Not have Swag Labs");

	}
	if(ob.button()==true)
	{
		System.out.println("Add to cart button is enabled");
	}
	else
	{
		System.out.println("Add to cart button is disabled");

	}
	
   // ob.sort();

	ob.productvalues();
	}

}
