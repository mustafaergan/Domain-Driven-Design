package com.example.ddd.domain.model;

import com.example.ddd.domain.exception.DomainValidationException;
import com.example.ddd.domain.exception.TakeOffNotAllowedException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Aircraft {
    private final String aircraftId;
    private Fuel fuel;
    private DoorStatus doorStatus;
    private Weather weather;
    private AircraftStatus status;

    public Aircraft(String aircraftId, Fuel fuel, DoorStatus doorStatus, Weather weather) {
        // Neden bu tasarim yapildi: Aggregate Root, tutarlilik kurallarini tek giris noktasinda toplar.
        this.aircraftId = validateAircraftId(aircraftId);
        this.fuel = Objects.requireNonNull(fuel, "Yakit bilgisi bos olamaz.");
        this.doorStatus = Objects.requireNonNull(doorStatus, "Kapi durumu bos olamaz.");
        this.weather = Objects.requireNonNull(weather, "Hava durumu bos olamaz.");
        this.status = AircraftStatus.ON_GROUND;
    }

    public void takeOff() {
        // Neden bu tasarim yapildi: Is kurallari entity icinde kalarak anemic model riski ortadan kaldirilir.
        validateTakeOffRules();
        this.status = AircraftStatus.AIRBORNE;
    }

    public void updateFuel(Fuel fuel) {
        this.fuel = Objects.requireNonNull(fuel, "Yakit bilgisi bos olamaz.");
    }

    public void updateDoorStatus(DoorStatus doorStatus) {
        this.doorStatus = Objects.requireNonNull(doorStatus, "Kapi durumu bos olamaz.");
    }

    public void updateWeather(Weather weather) {
        this.weather = Objects.requireNonNull(weather, "Hava durumu bos olamaz.");
    }

    public String getAircraftId() {
        return aircraftId;
    }

    public AircraftStatus getStatus() {
        return status;
    }

    public boolean isAirborne() {
        return status == AircraftStatus.AIRBORNE;
    }

    private void validateTakeOffRules() {
        if (status == AircraftStatus.AIRBORNE) {
            throw new TakeOffNotAllowedException("Kalkis engellendi: Ucak zaten havada.");
        }

        List<String> violations = new ArrayList<>();

        if (!fuel.isEnoughForTakeOff()) {
            violations.add("Yakit seviyesi minimum " + Fuel.MIN_TAKE_OFF_LEVEL + " olmalidir.");
        }

        if (!doorStatus.isClosed()) {
            violations.add("Kapilar kapali olmalidir.");
        }

        if (!weather.isSuitableForTakeOff()) {
            violations.add("Hava durumu kalkis icin uygun olmalidir.");
        }

        if (!violations.isEmpty()) {
            throw new TakeOffNotAllowedException("Kalkis engellendi: " + String.join(" ", violations));
        }
    }

    private String validateAircraftId(String aircraftId) {
        if (aircraftId == null || aircraftId.isBlank()) {
            throw new DomainValidationException("Aircraft kimligi bos olamaz.");
        }
        return aircraftId;
    }
}
