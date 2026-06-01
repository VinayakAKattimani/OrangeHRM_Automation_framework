package com.orangehrm.Base;

import com.orangehrm.pages.PIM.PIMHomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SideBar extends Page{
    public void goToAdmin(){
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][text()='Admin']"))).click();

    }

    public PIMHomePage goToPim(){
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][text()='PIM']"))).click();

        return new PIMHomePage();
    }

    public void goToLeave(){
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][text()='Leave']"))).click();

    }

    public void goToTime() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][text()='Leave']"))).click();

    }
    public void goToRecruitment(){
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][text()='Recruitment']"))).click();

    }
    public void goToMyInfo(){
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][text()='My Info']"))).click();

    }
    public void goToPerformance(){
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][text()='Performance']"))).click();

    }
    public void goToDashboard(){
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][text()='Dashboard']"))).click();

    }
    public void goToDirectory(){
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][text()='Directory']"))).click();

    }
    public void goToMaintenance(){
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][text()='Maintenance']"))).click();

    }
    public void goToClaim(){
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][text()='Claim']"))).click();

    }
    public void goToBuzz(){
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][text()='Buzz']"))).click();

    }

}
