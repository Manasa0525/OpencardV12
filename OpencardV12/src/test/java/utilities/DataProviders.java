package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	@DataProvider(name = "LoginData")
    public String[][] getData() throws IOException {

        String path = "D:\\Automation_Practice\\OpencardV12\\TestData\\Opencart_LoginData.xlsx"; // taking xl file from testData

        ExcelUtility xlutil = new ExcelUtility(path); // creating an object for XLUtility

        int totalrows = xlutil.getRowCount("LoginData");
        int totalcols = xlutil.getCellCount("LoginData", 1);

        String logindata[][] = new String[totalrows][totalcols]; 
        // created for two dimensional array which can store data

        for (int i = 1; i <= totalrows; i++) {  // read the data from xl storing in two dimensional array

            for (int j = 0; j < totalcols; j++) {  // i is rows j is col

                logindata[i - 1][j] = xlutil.getCellData("LoginData", i, j); // 1,0
            }
        }

        return logindata; // returning two dimension array
    }


}


