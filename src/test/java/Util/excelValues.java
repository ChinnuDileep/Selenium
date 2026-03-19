package Util;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class excelValues {
	public static String getCellValues(String exl,String sheet,int r,int c)
	{
		try {
			FileInputStream f=new FileInputStream(exl);
			XSSFWorkbook wb=new XSSFWorkbook(f);
			XSSFCell cell=wb.getSheet(sheet).getRow(r).getCell(c);
			if(cell.getCellType()==CellType.STRING)
			{
				return cell.getStringCellValue();
			}
			else {
				return cell.getRawValue();
			}
		}catch(Exception e)
		{
			return "";
		}
	}
	public static int getRowCount(String exl,String sheet)
	{
		try {
	
		FileInputStream f=new FileInputStream(exl);
		XSSFWorkbook wb=new XSSFWorkbook(f);
		return wb.getSheet(sheet).getLastRowNum();
		}
		catch(Exception e)
		{
			return 0;
		}
	}

}

