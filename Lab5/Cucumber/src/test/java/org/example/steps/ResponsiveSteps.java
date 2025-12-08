package org.example.steps;

import io.cucumber.java.en.Then;
import org.example.pages.ResponsivePage;
import static org.junit.Assert.assertTrue;

public class ResponsiveSteps {

    ResponsivePage r;

    @Then("meniul mobil este afisat")
    public void mobileMenuVisible() {
        r = new ResponsivePage(CommonSteps.driver);
        assertTrue(r.mobileMenuVisible());
    }
}
