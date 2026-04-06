package com.example.ddd.application;

import com.example.ddd.domain.model.Aircraft;

import java.util.Objects;

public class AircraftApplicationService {

    public void requestTakeOff(Aircraft aircraft) {
        // Neden bu tasarim yapildi: Application katmani use-case akisini yonetir, domain kuralini entity calistirir.
        Objects.requireNonNull(aircraft, "Ucak nesnesi bos olamaz.");
        aircraft.takeOff();
    }
}
