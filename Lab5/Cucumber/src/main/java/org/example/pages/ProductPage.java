package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {

    private WebDriver driver;

    private By productName = By.id("product-name");
    private By productPrice = By.id("product-price");
    private By addToCartBtn = By.id("add-to-cart");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isNameVisible() {
        return driver.findElement(productName).isDisplayed();
    }

    public boolean isPriceVisible() {
        return driver.findElement(productPrice).isDisplayed();
    }

    public boolean isAddToCartVisible() {
        return driver.findElement(addToCartBtn).isDisplayed();
    }
}
