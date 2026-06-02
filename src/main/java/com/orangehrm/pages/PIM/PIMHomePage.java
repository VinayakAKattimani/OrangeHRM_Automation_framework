package com.orangehrm.pages.PIM;

import com.orangehrm.Base.Page;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PIMHomePage extends Page {
    public AddEmployee goToAddEmployee() {
//        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@class='oxd-topbar-body-nav-tab-item'][text()='Add Employee']"))).click();
        click(OR.getProperty("addEmpBtn"));
        return new AddEmployee();
    }
}
