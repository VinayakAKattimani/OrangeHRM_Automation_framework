package com.orangehrm.pages.PIM;

import com.orangehrm.Base.Page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AddEmployee extends Page {
    public void createEmployee(String firstName, String middleName, String lastName, String userName, String status, String password) {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='firstName']"))).sendKeys(firstName);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='middleName']"))).sendKeys(middleName);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='lastName']"))).sendKeys(lastName);
        WebElement toggle = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector(".oxd-switch-input")));

        toggle.click();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Username']/following::input[1]"))).sendKeys(userName);

        if(status.equals("Enabled")) {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Enabled']"))).click();
        } else if (status.equals("Disabled")) {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[text()='Disabled']"))).click();
        }

        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='password'][@class='oxd-input oxd-input--active']"))).sendKeys(password);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='password'][@class='oxd-input oxd-input--active']"))).sendKeys(password);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[text()=' Save ']"))).click();

    }
}
