package com.orangehrm.pages.admin;

import com.orangehrm.Base.Page;
import com.orangehrm.Base.SideBar;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AddingUserPage extends Page {
    SideBar menu = new SideBar();

    public void addUser(String role, String eName) {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='User Role']/following::div[contains(@class,'oxd-select-text')][1]"))).click();
        if(role.equals("Admin")) {
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='oxd-select-option']/span[text()='Admin']"))).click();
        } else if (role.equals("ESS")) {
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='oxd-select-option']/span[text()='ESS']"))).click();
        }
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='Type for hints...']"))).sendKeys(eName);


    }

    public void editUser() {

    }

    public void deleteUser() {

    }
}
