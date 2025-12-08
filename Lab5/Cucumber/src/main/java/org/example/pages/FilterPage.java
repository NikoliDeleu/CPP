package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FilterPage {

    private WebDriver driver;

    private By categoryItem = By.cssSelector(".product-category");

    public FilterPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean allProductsOf(String category) {
        return driver.findElements(categoryItem)
                .stream()
                .allMatch(el -> el.getText().equals(category));
    }
}
