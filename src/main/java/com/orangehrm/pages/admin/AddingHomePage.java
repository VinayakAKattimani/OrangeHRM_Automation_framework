package com.orangehrm.pages.admin;

import com.orangehrm.Base.Page;
import org.openqa.selenium.By;

public class AddingHomePage extends Page {
    public void verifyTxtAdminHome() {

    }
    public void userManagementDropDown() {
        driver.findElement(By.xpath("//nav/ul/li[1]/span[@class='oxd-topbar-body-nav-tab-item']")).click();
        driver.findElement(By.xpath("//a[@class='oxd-topbar-body-nav-tab-link']")).click();

    }

    public void jobDropDown() {

    }
}
