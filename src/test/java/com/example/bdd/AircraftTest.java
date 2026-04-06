package com.example.bdd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AircraftTest {
    @Test
    void takeOff_allConditionsMet_returnsTrue() {
        // TEST ADIMI: tum sartlar saglandiginda kalkis izni verilmeli.
        Aircraft aircraft = new Aircraft(50, true, true);

        boolean result = aircraft.takeOff();

        assertTrue(result);
    }

    @Test
    void takeOff_fuelBelowMinimum_returnsFalse() {
        // TEST ADIMI: yakit seviyesi minimumun altinda ise kalkis reddedilmeli.
        Aircraft aircraft = new Aircraft(49, true, true);

        boolean result = aircraft.takeOff();

        assertFalse(result);
    }

    @Test
    void takeOff_doorsOpen_returnsFalse() {
        // TEST ADIMI: kapilar acik ise kalkis reddedilmeli.
        Aircraft aircraft = new Aircraft(80, false, true);

        boolean result = aircraft.takeOff();

        assertFalse(result);
    }

    @Test
    void takeOff_weatherNotSuitable_returnsFalse() {
        // TEST ADIMI: hava durumu uygun degilse kalkis reddedilmeli.
        Aircraft aircraft = new Aircraft(80, true, false);

        boolean result = aircraft.takeOff();

        assertFalse(result);
    }
}
