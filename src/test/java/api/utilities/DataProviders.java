package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

    // ✅ 1. All data provider
    @DataProvider(name = "Data")
    public Object[][] getAllUserData() throws IOException {
        String path = System.getProperty("user.dir") + "//testdata//UserData.xlsx";
        XLUtility xl = new XLUtility(path);

        int rowCount = xl.getRowCount("Sheet1");
        int cellCount = xl.getCellCount("Sheet1", 1);

        Object[][] data = new Object[rowCount][cellCount];

        for (int i = 1; i <= rowCount; i++) {   // start from row 1 (skip header row 0)
            for (int j = 0; j < cellCount; j++) {
                data[i - 1][j] = xl.getCellData("Sheet1", i, j);
            }
        }
        return data;
    }

    // ✅ 2. Only usernames provider
    @DataProvider(name = "UserNames")
    public Object[][] getUserNames() throws IOException {
        String path = System.getProperty("user.dir") + "//testdata//UserData.xlsx";
        XLUtility xl = new XLUtility(path);

        int rowCount = xl.getRowCount("Sheet1");

        Object[][] data = new Object[rowCount][1];

        for (int i = 1; i <= rowCount; i++) {
            data[i - 1][0] = xl.getCellData("Sheet1", i, 1);  // column 1 = UserName
        }
        return data;
    }
}
