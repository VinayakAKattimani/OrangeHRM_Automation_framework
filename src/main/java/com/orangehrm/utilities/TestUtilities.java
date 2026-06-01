package com.orangehrm.utilities;

import com.orangehrm.Base.Page;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Date;

public class TestUtilities extends Page {
    public static String screenshotPath;
    public static String screenshotName;

    public static void captureScreenshot() throws IOException {
        File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Date d = new Date();
        screenshotName = d.toString().replace(":", "_").replace(" ", "_") + ".jpg";
        FileUtils.copyFile(scrFile, new File(System.getProperty("user.dir") + "\\target\\surefire-reports\\html\\" + screenshotName));
    }

    @DataProvider(name = "dp")
    public Object[][] getData(Method m) {

        String sheetName = m.getName();

        int rows = excel.getRowCount(sheetName);
        int cols = excel.getColumnCount(sheetName);

        ArrayList<Object[]> dataList = new ArrayList<>();

        for (int rowNum = 2; rowNum <= rows; rowNum++) {

            boolean isEmpty = true;

            Object[] rowData = new Object[cols];

            for (int colNum = 0; colNum < cols; colNum++) {

                String cellData =
                        excel.getCellData(sheetName, colNum, rowNum);

                rowData[colNum] = cellData;

                if (cellData != null &&
                        !cellData.trim().isEmpty()) {

                    isEmpty = false;
                }
            }

            if (!isEmpty) {
                dataList.add(rowData);
            }
        }

        return dataList.toArray(new Object[0][]);
    }
}

