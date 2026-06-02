package com.orangehrm.testcases;

import com.orangehrm.Base.Page;
import com.orangehrm.Base.SideBar;
import com.orangehrm.login.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest{

    @Test
    public void loginTest(){
        LoginPage login = new LoginPage();
        SideBar bar = login.doLogin("Admin", "admin123");
    }
}
