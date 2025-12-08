package org.example.steps;

import io.cucumber.java.en.*;
import org.example.pages.WomenPage;
import static org.junit.Assert.*;

public class WomenSteps {

    WomenPage women;

    @When("deschid pagina Women")
    public void openWomen() {
        women = new WomenPage(CommonSteps.driver);
        women.open();
    }

    @Then("sunt afisate minim 1 produs")
    public void atLeastOneProduct() {
        assertTrue(women.getProductCount() > 0);
    }

    @When("selectez primul produs")
    public void selectFirst() {
        women = new WomenPage(CommonSteps.driver);
        women.clickFirstProduct();
    }

    @Then("pagina produsului este afisata")
    public void productPageShown() {
        assertTrue(CommonSteps.driver.getCurrentUrl().contains("Product"));
    }
}
