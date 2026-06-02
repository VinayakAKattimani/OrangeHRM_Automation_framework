package com.orangehrm.testcases;

import com.orangehrm.Base.Page;
import org.testng.annotations.AfterSuite;

public class BaseTest {




    @AfterSuite
    public void tearDown() {
        Page.quit();
    }
}
