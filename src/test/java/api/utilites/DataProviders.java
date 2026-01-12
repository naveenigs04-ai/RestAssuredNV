package api.utilites;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

 @DataProvider(name="Data")	
 public String[][] getAllData() throws IOException
 {
	 
	 String path=System.getProperty("user.dir")+ "//testData//Userdata.xlsx";
	 System.out.println("++++++++++"+ path);
	 ExcelUtitility xcel=new ExcelUtitility(path);
	 
	 int rownum = xcel.getRowCount("Sheet1");
	 int colcount=xcel.getCellCount("Sheet1", 1);	
	 System.out.println("Column Count" + colcount);
	 
	 String apiData[][]=new String[rownum][colcount];
	 
	 for(int i=1;i<=rownum;i++)
	 {
		 
		 for(int j=0;j<colcount;j++)
		 {
			 apiData[i-1][j]=xcel.getCellData("Sheet1",i, j);
//			 System.out.println("Value of i" + i);
//			 System.out.println("value of j" + j);
//			 System.out.println("Row" + apiData[i-1][j]);
		 }
	 } 
	 System.out.println(apiData);
	 return apiData;
 }
	
 @DataProvider(name="UserNames")
 
 public String[] getUsersNames() throws IOException
 {
	 
	 String path=System.getProperty("user.dir")+ "//testData//Userdata.xlsx";
	 ExcelUtitility xcel=new ExcelUtitility(path);
	 
	 int rownum = xcel.getRowCount("Sheet1");
	  
	 
	 String apiData[]=new String[rownum];
	 
	 for(int i=1;i<=rownum;i++)
	 {
		 
		 
			 apiData[i-1]=xcel.getCellData("Sheet1",i,1);
		 
	 } 
	 return apiData;
 }
 
 
 }
 