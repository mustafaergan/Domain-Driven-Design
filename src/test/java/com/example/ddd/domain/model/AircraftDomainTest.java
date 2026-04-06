package com.example.ddd.domain.model;

import com.example.ddd.domain.exception.DomainValidationException;
import com.example.ddd.domain.exception.TakeOffNotAllowedException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AircraftDomainTest {

    @Test
    void takeOff_kurallarSaglandiginda_havalanir() {
        Aircraft aircraft = new Aircraft("TC-DDD-01", new Fuel(60), DoorStatus.closed(), Weather.suitable());

        aircraft.takeOff();

        assertTrue(aircraft.isAirborne());
        assertEquals(AircraftStatus.AIRBORNE, aircraft.getStatus());
    }

    @Test
    void takeOff_yakitYetersizse_exceptionFirlatir() {
        Aircraft aircraft = new Aircraft("TC-DDD-02", new Fuel(40), DoorStatus.closed(), Weather.suitable());

        TakeOffNotAllowedException exception = assertThrows(TakeOffNotAllowedException.class, aircraft::takeOff);

        assertTrue(exception.getMessage().contains("Yakit seviyesi minimum"));
    }

    @Test
    void takeOff_kapilarAciksa_exceptionFirlatir() {
        Aircraft aircraft = new Aircraft("TC-DDD-03", new Fuel(80), DoorStatus.open(), Weather.suitable());

        TakeOffNotAllowedException exception = assertThrows(TakeOffNotAllowedException.class, aircraft::takeOff);

        assertTrue(exception.getMessage().contains("Kapilar kapali"));
    }

    @Test
    void takeOff_havaDurumuUygunDegilse_exceptionFirlatir() {
        Aircraft aircraft = new Aircraft("TC-DDD-04", new Fuel(80), DoorStatus.closed(), Weather.unsuitable());

        TakeOffNotAllowedException exception = assertThrows(TakeOffNotAllowedException.class, aircraft::takeOff);

        assertTrue(exception.getMessage().contains("Hava durumu"));
    }

    @Test
    void constructor_aircraftIdBosIse_validationExceptionFirlatir() {
        assertThrows(DomainValidationException.class,
                () -> new Aircraft("  ", new Fuel(80), DoorStatus.closed(), Weather.suitable()));
    }
}
