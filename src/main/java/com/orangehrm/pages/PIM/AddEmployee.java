package com.orangehrm.pages.PIM;

import com.orangehrm.Base.Page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AddEmployee extends Page {
    public void createEmployee(String firstName, String middleName, String lastName, String userName, String status, String password) {
//        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='firstName']"))).sendKeys(firstName);
//        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='middleName']"))).sendKeys(middleName);
//        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='lastName']"))).sendKeys(lastName);


        type("firstNameInput_XPATH", firstName);
        type("middleNameInput_XPATH", middleName);
        type("lastNameInput_XPATH", lastName);

        WebElement toggle = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector(OR.getProperty("signupToggle_CSS"))));

        toggle.click();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
//        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Username']/following::input[1]"))).sendKeys(userName);
        type("usernameInputPIM_XPATH",userName);
        if(status.equals("Enabled")) {
//            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Enabled']"))).click();
            click("status_enabled_XPATH");
        } else if (status.equals("Disabled")) {
//            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Disabled']"))).click();
            click("status_disabled_XPATH");
        }

//        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='password'][@class='oxd-input oxd-input--active']"))).sendKeys(password);
//        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='password'][@class='oxd-input oxd-input--active']"))).sendKeys(password);
//        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[text()=' Save ']"))).click();
        type("PIMEmpPassword_XPATH", password);
        type("PIMEmpRePassword_XPATH", password);
        click("saveBtn_XPATH");

    }
}
