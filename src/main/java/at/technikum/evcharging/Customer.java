package at.technikum.evcharging;

public record Customer(String id, String firstName, String lastName, String email, PrepaidAccount account) {
}
