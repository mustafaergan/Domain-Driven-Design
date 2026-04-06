package com.example.ddd.domain.model;

import com.example.ddd.domain.exception.DomainValidationException;

import java.util.Objects;

public final class Fuel {
    public static final int MIN_TAKE_OFF_LEVEL = 50;
    public static final int MAX_LEVEL = 100;

    private final int level;

    public Fuel(int level) {
        // Neden bu tasarim yapildi: Value Object, gecersiz veriyi sinirda yakalayarak domaini korur.
        if (level < 0 || level > MAX_LEVEL) {
            throw new DomainValidationException("Yakit seviyesi 0 ile 100 arasinda olmalidir.");
        }
        this.level = level;
    }

    public int getLevel() {
        return level;
    }

    public boolean isEnoughForTakeOff() {
        return level >= MIN_TAKE_OFF_LEVEL;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Fuel fuel)) {
            return false;
        }
        return level == fuel.level;
    }

    @Override
    public int hashCode() {
        return Objects.hash(level);
    }
}
