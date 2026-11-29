package at.fhtw.evcharging.steps;

import at.fhtw.evcharging.model.ChargerStatus;
import at.fhtw.evcharging.model.ChargerType;
import io.cucumber.java.ParameterType;

/**
 * Custom Cucumber parameter types used in the step expressions.
 */
public class ParameterTypes {

    /** {chargerType} matches AC or DC. */
    @ParameterType("AC|DC")
    public ChargerType chargerType(String type) {
        return ChargerType.valueOf(type);
    }

    /** {chargerStatus} matches AVAILABLE, OCCUPIED or OUT_OF_ORDER. */
    @ParameterType("AVAILABLE|OCCUPIED|OUT_OF_ORDER")
    public ChargerStatus chargerStatus(String status) {
        return ChargerStatus.valueOf(status);
    }

    /** The acting role of a step: {role} matches "owner" or "customer". */
    @ParameterType("owner|customer")
    public String role(String role) {
        return role;
    }
}
