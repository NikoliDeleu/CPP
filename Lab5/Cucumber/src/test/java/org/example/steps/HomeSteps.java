package org.example.steps;

import io.cucumber.java.en.*;
import org.example.pages.HomePage;
import static org.junit.Assert.*;

public class HomeSteps {

    HomePage home;

    @When("deschid pagina principala")
    public void openHome() {
        home = new HomePage(CommonSteps.driver);
        home.open();
    }

    @Then("titlul paginii este {string}")
    public void titleIs(String title) {
        assertEquals(title, home.getTitle());
    }

    @Then("meniul contine optiunea {string}")
    public void menuContains(String option) {
        assertTrue(home.menuContains(option));
    }
}
