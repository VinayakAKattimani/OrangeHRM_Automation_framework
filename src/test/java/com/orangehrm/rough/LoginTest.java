package com.orangehrm.rough;

import com.orangehrm.Base.SideBar;
import com.orangehrm.login.LoginPage;
import com.orangehrm.pages.PIM.AddEmployee;
import com.orangehrm.pages.PIM.PIMHomePage;

public class LoginTest {
    public static void main(String[] args) {
        LoginPage login = new LoginPage();
        SideBar bar = login.doLogin("Admin", "admin123");
        PIMHomePage php = bar.goToPim();
        AddEmployee ae = php.goToAddEmployee();
        ae.createEmployee("Book","page","classmate","classmate12","Disabled","Vinayak@123456");

    }
}
