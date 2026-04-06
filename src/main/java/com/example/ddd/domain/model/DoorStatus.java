package com.example.ddd.domain.model;

import java.util.Objects;

public final class DoorStatus {
    private final boolean closed;

    private DoorStatus(boolean closed) {
        this.closed = closed;
    }

    public static DoorStatus closed() {
        return new DoorStatus(true);
    }

    public static DoorStatus open() {
        return new DoorStatus(false);
    }

    public boolean isClosed() {
        return closed;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DoorStatus doorStatus)) {
            return false;
        }
        return closed == doorStatus.closed;
    }

    @Override
    public int hashCode() {
        return Objects.hash(closed);
    }
}
