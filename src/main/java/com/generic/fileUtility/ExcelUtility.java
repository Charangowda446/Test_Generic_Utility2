package com.generic.fileUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

    public String getDataFromExcel(String sheetName, int row, int cell) throws Throwable {

        FileInputStream fs = new FileInputStream("./excelData/NinzaCRM.xlsx");
        Workbook wb = WorkbookFactory.create(fs);
        String data = null;
//      DataFormatter df = new DataFormatter();
//      String data = df.formatCellValue(wb.getSheet(sheetName).getRow(row).getCell(cell));

        Cell cellValue = wb.getSheet(sheetName).getRow(row).getCell(cell);

        if (cellValue.getCellType() == CellType.STRING) {
            data = cellValue.getStringCellValue();
        } 
        else if (cellValue.getCellType() == CellType.NUMERIC) {
            long numValue = (long) cellValue.getNumericCellValue();
            data = String.valueOf(numValue);
        }

        wb.close();
        return data;
    }
    
/*
	public String getDataFromExcel(String sheetName , int row , int cell , String DataType) throws Throwable  {
		
		FileInputStream fs = new FileInputStream("./testdata/NinzaCRM.xlsx");
		Workbook wb = WorkbookFactory.create(fs);
		String data="";
		   if(DataType=="String") 
		   {
			   data = wb.getSheet(sheetName).getRow(row).getCell(cell).getStringCellValue();
		   }
		   else 
		   {
			   int numValue = (int) wb.getSheet(sheetName).getRow(row).getCell(cell).getNumericCellValue();
			   data= String.valueOf(numValue);
		   }
		wb.close();
		return data;
	}
*/
    
	public int getRowcount(String sheetName) throws Throwable  {
		
		FileInputStream fs = new FileInputStream("./excelData/NinzaCRM.xlsx");
		Workbook wb = WorkbookFactory.create(fs);
		int data = wb.getSheet(sheetName).getLastRowNum();
		return data;
		
	}
	
	public void setDataIntoExcel(String sheetName , int row , int cell , String data) throws Throwable {
		
		FileInputStream fs = new FileInputStream("./excelData/NinzaCRM.xlsx");
		Workbook wb = WorkbookFactory.create(fs);
		wb.getSheet(sheetName).getRow(row).createCell(cell);
		
		FileOutputStream fos = new FileOutputStream("./excelData/NinzaCRM.xlsx");
		wb.write(fos);
		wb.close();
	}

}
