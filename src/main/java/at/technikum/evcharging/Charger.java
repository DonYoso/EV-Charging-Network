package at.technikum.evcharging;

import java.util.Objects;

public record Charger(String id, ChargerType type, ChargerStatus status) {
    public Charger {
        Objects.requireNonNull(id);
        Objects.requireNonNull(type);
        Objects.requireNonNull(status);
    }

    public boolean isAvailable() {
        return status == ChargerStatus.AVAILABLE;
    }
}
