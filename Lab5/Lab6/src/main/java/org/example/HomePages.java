package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;

    private By productCards = By.cssSelector(".product-card");
    private By contactLink = By.linkText("Contact");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open(String page) {
        if (page.equals("womens")){
            driver.get("http://localhost/womens.html");
        } else if (page.equals("mens")){
            driver.get("http://localhost/mens.html");
        }
    }

    public int getProductsCount() {
        return driver.findElements(productCards).size();
    }

    public void navigateTo(String page) {
        if (page.equals("Contact")){
            driver.findElement(contactLink).click();
        }
    }
}
