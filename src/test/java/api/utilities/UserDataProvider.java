package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class UserDataProvider {
	
	@DataProvider(name="Data")
	public String [][] getAllData() throws IOException{
		String path = System.getProperty("user.dir")+"//testdata//testdata.xlsx";
		ExcelUtility xlutil = new ExcelUtility(path);
		
		int rowcount = xlutil.getRowCount("Usertestdata");
		int colcount = xlutil.getCellCount("Usertestdata", 1);
		String apiData[][] = new String[rowcount][colcount];
		
		for(int i=1;i<=rowcount;i++)
		{
			for(int j=0;j<colcount;j++)
			{
				apiData[i-1][j]=xlutil.getCellData("Usertestdata", i, j);
			}
		}
		
		return apiData;
	}
	
	@DataProvider(name="UserName")
	public String[] getUserName()  throws IOException{
		
		String path = System.getProperty("user.dir")+"//testdata//testdata.xlsx";
		ExcelUtility xlutil = new ExcelUtility(path);
		
		int rowcount = xlutil.getRowCount("Usertestdata");
		String apiData[]= new String[rowcount];
		
		for(int i=1;i<=rowcount;i++)
		{		
				apiData[i-1]=xlutil.getCellData("Usertestdata", i, 1);
		}
		
		return apiData;
		
	}
	
}
