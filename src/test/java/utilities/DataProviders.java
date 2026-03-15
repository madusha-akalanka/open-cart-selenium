package utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;


public class DataProviders {

    @DataProvider(name = "LoginData")
    public String[][] getData() throws IOException {

        String path = "testData/Opencart_LoginData.xlsx";

        ExcelUtility xlutility = new ExcelUtility(path);

        int totlaRows = xlutility.getRowCount("Sheet1");
        int totalcols = xlutility.getCellCount("Sheet1", 1);

        String logindata[][] = new String[totlaRows][totalcols];

        for (int i = 1; i <= totlaRows; i++) {
            for (int j = 0; j < totalcols; j++) {
                logindata[i - 1][j] = xlutility.getCellData("Sheet1", i, j);

            }
        }
        return logindata;

    }
}
