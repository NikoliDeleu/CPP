package org.example.steps;

import io.cucumber.java.en.Then;
import org.example.pages.ProductPage;
import static org.junit.Assert.*;

public class ProductSteps {

    ProductPage page;

    @Then("numele produsului este afisat")
    public void nameShown() {
        page = new ProductPage(CommonSteps.driver);
        assertTrue(page.isNameVisible());
    }

    @Then("pretul produsului este afisat")
    public void priceShown() {
        page = new ProductPage(CommonSteps.driver);
        assertTrue(page.isPriceVisible());
    }

    @Then("butonul Add to Cart este afisat")
    public void cartButton() {
        page = new ProductPage(CommonSteps.driver);
        assertTrue(page.isAddToCartVisible());
    }
}
