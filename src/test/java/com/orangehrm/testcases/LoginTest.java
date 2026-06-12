package com.orangehrm.testcases;

import com.orangehrm.Base.Page;
import com.orangehrm.Base.SideBar;
import com.orangehrm.login.LoginPage;
import com.orangehrm.utilities.TestUtilities;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest{

    @Test(dataProviderClass = TestUtilities.class, dataProvider = "dp")
    public void loginTest(String username, String password){
        LoginPage login = new LoginPage();
        SideBar bar = login.doLogin(username, password);
    }
    @Test
    public void testForgetPassword() {
        Assert.fail();
    }
}
