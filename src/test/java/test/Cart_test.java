package test;


import org.testng.annotations.Test;

import Base.baseSwag;
import page.Cart;

public class Cart_test extends baseSwag
{
	
	@Test
	public void test() throws InterruptedException
	{
		test=report.createTest("Cart page");

		Cart ob= new Cart(d);
		
		ob.values1();
	}

}
