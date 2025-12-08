package org.example.steps;

import io.cucumber.java.en.*;
import org.example.pages.FilterPage;
import org.example.pages.WomenPage;
import static org.junit.Assert.*;

public class FilterSteps {

    FilterPage filter;
    WomenPage women;

    @When("selectez categoria {string}")
    public void chooseCategory(String cat) {
        // presupunem ca tu ai HTML-ul cu butoane categorii
        // aici doar verificarea finala se face
    }

    @Then("toate produsele afisate sunt din categoria {string}")
    public void allAre(String cat) {
        filter = new FilterPage(CommonSteps.driver);
        assertTrue(filter.allProductsOf(cat));
    }
}
