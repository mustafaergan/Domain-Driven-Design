package com.example.bdd.bdd;

import com.example.bdd.Aircraft;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AircraftStepDefinitions {
    private int fuelLevel;
    private boolean doorsClosed;
    private boolean weatherSuitable;
    private boolean takeOffResult;
    private Aircraft aircraft;

    @Given("yakit seviyesi {int}")
    public void yakitSeviyesi(int fuelLevel) {
        // Senaryoda verilen yakit degeri domain nesnesi olusmadan once saklanir.
        this.fuelLevel = fuelLevel;
    }

    @And("kapilar kapali")
    public void kapilarKapali() {
        // Bu adim kapilarin kalkis icin uygun durumda oldugunu temsil eder.
        this.doorsClosed = true;
    }

    @And("kapilar acik")
    public void kapilarAcik() {
        // Bu adim guvenlik kuralini ihlal eden kapi durumunu temsil eder.
        this.doorsClosed = false;
    }

    @And("hava durumu uygun")
    public void havaDurumuUygun() {
        // Hava kosulu uygun ise kalkis kurali bu adimdan gecer.
        this.weatherSuitable = true;
    }

    @And("hava durumu uygun degil")
    public void havaDurumuUygunDegil() {
        // Hava kosulu uygun degilse kalkis kurali ihlal edilir.
        this.weatherSuitable = false;
    }

    @When("ucak kalkis yapmayi dener")
    public void ucakKalkisYapmayiDener() {
        // Her senaryoda adim verilerinden yeni bir aircraft olusturup davranisi test ederiz.
        aircraft = new Aircraft(fuelLevel, doorsClosed, weatherSuitable);
        takeOffResult = aircraft.takeOff();
    }

    @Then("kalkis basarili olmali")
    public void kalkisBasariliOlmali() {
        // Basarili kalkista hem donus degeri hem de ucagin durumu dogrulanir.
        assertTrue(takeOffResult);
        assertTrue(aircraft.isAirborne());
    }

    @Then("kalkis engellenmeli")
    public void kalkisEngellenmeli() {
        // Kural ihlalinde kalkis olmamali ve ucak yerde kalmalidir.
        assertFalse(takeOffResult);
        assertFalse(aircraft.isAirborne());
    }
}
