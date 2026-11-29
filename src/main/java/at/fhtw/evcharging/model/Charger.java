package at.fhtw.evcharging.model;

/**
 * A single charging point of a charging station. A new charger is always AVAILABLE.
 */
public class Charger {

    private final String chargerId;
    private final ChargerType type;
    private ChargerStatus status;

    public Charger(String chargerId, ChargerType type) {
        if (type == null) {
            throw new IllegalArgumentException("Charger type must not be empty");
        }
        this.chargerId = chargerId;
        this.type = type;
        this.status = ChargerStatus.AVAILABLE;
    }

    public String getChargerId() {
        return chargerId;
    }

    public ChargerType getType() {
        return type;
    }

    public ChargerStatus getStatus() {
        return status;
    }

    public void setStatus(ChargerStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Charger status must not be empty");
        }
        this.status = status;
    }

    public boolean isAvailable() {
        return status == ChargerStatus.AVAILABLE;
    }

    @Override
    public String toString() {
        return chargerId + " [" + type + ", " + status + "]";
    }
}
