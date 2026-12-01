package at.technikum.evcharging;

import java.math.BigDecimal;

public record PrepaidAccount(String id, BigDecimal balance) {
    static PrepaidAccount openFor(String customerId) {
        return new PrepaidAccount("PA-" + customerId, BigDecimal.ZERO.setScale(2));
    }
}
