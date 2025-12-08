package org.example.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.pages.HomePage;
import static org.junit.Assert.assertTrue;

public class HomeSteps {

    HomePage homePage;

    @When("deschid pagina {string}")
    public void deschid_pagina(String page) {
        homePage = new HomePage(CommonSteps.driver);
        homePage.open(page);
    }

    @Then("produsele sunt afișate pe homepage")
    public void produse_afisate() {
        assertTrue(homePage.getProductsCount() > 0);
    }

    @When("navighez la pagina {string}")
    public void navighez_catre(String page) {
        homePage.navigateTo(page);
    }

    @Then("pagina Contact este deschisă")
    public void pagina_contact() {
        assertTrue(CommonSteps.driver.getCurrentUrl().contains("contact"));
    }
}
