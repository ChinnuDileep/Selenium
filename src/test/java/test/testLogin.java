package test;

import org.testng.annotations.Test;

import Base.baseSwag;
import Util.excelValues;
import page.login;

public class testLogin extends baseSwag
{
	@Test(priority=1)
	public void test1()
	{
		test=report.createTest("Login page");

		login ob= new login(d);
		String exl="C:\\Users\\hp\\Desktop\\Book2.xlsx";
		String sheet="Sheet1";
		int rowcount=excelValues.getRowCount(exl, sheet);
		for(int i=1;i<=rowcount;i++)
		{
			
			String Username=excelValues.getCellValues(exl, sheet, i, 0);
			System.out.println("username:"+Username);
			String Password=excelValues.getCellValues(exl, sheet, i, 1);
			System.out.println("password:"+Password);
			ob.values(Username, Password);
			String acurl=d.getCurrentUrl();
			String exturl="https://www.saucedemo.com/inventory.html";
			if(acurl.equals(exturl))
			{
				System.out.println("Test pass");
			}
			else
			{
				System.out.println("Test fail");
			}
			}

	}
	
}
