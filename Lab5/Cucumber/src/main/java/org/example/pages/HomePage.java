package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;

    private By menuWomen = By.linkText("Women");
    private By menuMen = By.linkText("Men");
    private By menuContact = By.linkText("Contact");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    private static final String BASE_URL = "http://localhost:8080";

    public void open() {
        driver.get(BASE_URL + "/Home.html");
    }

    public boolean menuContains(String option) {
        switch (option) {
            case "Women":
                return driver.findElement(menuWomen).isDisplayed();
            case "Men":
                return driver.findElement(menuMen).isDisplayed();
            case "Contact":
                return driver.findElement(menuContact).isDisplayed();
        }
        return false;
    }

    public String getTitle() {
        return driver.getTitle();
    }
}
