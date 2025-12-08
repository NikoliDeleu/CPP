package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WomenPage {

    private WebDriver driver;

    private By products = By.cssSelector(".product-card");
    private By firstProduct = By.cssSelector(".product-card:first-of-type a");

    public WomenPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("http://localhost/Women.html");
    }

    public int getProductCount() {
        return driver.findElements(products).size();
    }

    public void clickFirstProduct() {
        driver.findElement(firstProduct).click();
    }
}
