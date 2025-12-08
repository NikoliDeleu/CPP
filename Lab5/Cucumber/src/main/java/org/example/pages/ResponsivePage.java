package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ResponsivePage {

    private WebDriver driver;

    private By mobileMenu = By.id("mobile-menu");

    public ResponsivePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean mobileMenuVisible() {
        return driver.findElement(mobileMenu).isDisplayed();
    }
}
