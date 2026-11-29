package at.fhtw.evcharging.model;

/**
 * A registered customer of the charging network, owning exactly one prepaid account.
 */
public class Customer {

    private final String customerId;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final PrepaidAccount account;

    public Customer(String customerId, String firstName, String lastName, String email, PrepaidAccount account) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.account = account;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getEmail() {
        return email;
    }

    public PrepaidAccount getAccount() {
        return account;
    }

    @Override
    public String toString() {
        return customerId + " " + getFullName() + " <" + email + ">";
    }
}
