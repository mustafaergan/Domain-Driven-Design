package com.example.bdd;

public class Aircraft {
    private final int fuelLevel;
    private final boolean doorsClosed;
    private final boolean weatherSuitable;
    private boolean airborne;

    public Aircraft(int fuelLevel, boolean doorsClosed, boolean weatherSuitable) {
        this.fuelLevel = fuelLevel;
        this.doorsClosed = doorsClosed;
        this.weatherSuitable = weatherSuitable;
    }

    public boolean takeOff() {
        // Bu metot kalkis kararini tek bir noktada verir ve davranisi acik hale getirir.
        if (!canTakeOff()) {
            return false;
        }
        airborne = true;
        return true;
    }

    // Kurallari bir arada tutarak tekrar eden kontrol kodlarini engelleriz.
    private boolean canTakeOff() {
        return fuelLevel >= 50 && doorsClosed && weatherSuitable;
    }

    public boolean isAirborne() {
        return airborne;
    }
}
