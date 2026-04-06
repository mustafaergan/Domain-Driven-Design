package com.example.ddd.domain.model;

import java.util.Objects;

public final class Weather {
    private final boolean suitableForTakeOff;

    private Weather(boolean suitableForTakeOff) {
        this.suitableForTakeOff = suitableForTakeOff;
    }

    public static Weather suitable() {
        return new Weather(true);
    }

    public static Weather unsuitable() {
        return new Weather(false);
    }

    public boolean isSuitableForTakeOff() {
        return suitableForTakeOff;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Weather weather)) {
            return false;
        }
        return suitableForTakeOff == weather.suitableForTakeOff;
    }

    @Override
    public int hashCode() {
        return Objects.hash(suitableForTakeOff);
    }
}
