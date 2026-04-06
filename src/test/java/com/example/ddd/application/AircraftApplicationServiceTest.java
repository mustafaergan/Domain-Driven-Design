package com.example.ddd.application;

import com.example.ddd.domain.exception.TakeOffNotAllowedException;
import com.example.ddd.domain.model.Aircraft;
import com.example.ddd.domain.model.DoorStatus;
import com.example.ddd.domain.model.Fuel;
import com.example.ddd.domain.model.Weather;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AircraftApplicationServiceTest {

    @Test
    void requestTakeOff_gecerliUcakIle_havalanmayiBaslatir() {
        AircraftApplicationService service = new AircraftApplicationService();
        Aircraft aircraft = new Aircraft("TC-DDD-05", new Fuel(70), DoorStatus.closed(), Weather.suitable());

        service.requestTakeOff(aircraft);

        assertTrue(aircraft.isAirborne());
    }

    @Test
    void requestTakeOff_kuralIhlalinde_domainExceptionYayilir() {
        AircraftApplicationService service = new AircraftApplicationService();
        Aircraft aircraft = new Aircraft("TC-DDD-06", new Fuel(30), DoorStatus.closed(), Weather.suitable());

        assertThrows(TakeOffNotAllowedException.class, () -> service.requestTakeOff(aircraft));
    }
}
