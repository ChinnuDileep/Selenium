package test;

import org.testng.annotations.Test;

import Base.baseSwag;
import page.Checkout;

public class Checkout_test extends baseSwag
{
	@Test
	public void test() throws InterruptedException
	{
		test=report.createTest("Checkout page");

	Checkout ob= new Checkout(d);
		
		ob.values("Diya", "Vinay", "12345");
	}

}
