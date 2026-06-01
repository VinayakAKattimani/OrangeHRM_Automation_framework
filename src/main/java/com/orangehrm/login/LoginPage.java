package com.orangehrm.login;

import com.orangehrm.Base.Page;
import com.orangehrm.Base.SideBar;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends Page {
    public SideBar doLogin(String username, String password) {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[name='username']"))).sendKeys(username);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[name='password']"))).sendKeys(password);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("button[type='submit']"))).click();

        return new SideBar();
    }

    public void goToForgotPassword() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("p[class='oxd-text oxd-text--p orangehrm-login-forgot-header']"))).click();
    }
}
