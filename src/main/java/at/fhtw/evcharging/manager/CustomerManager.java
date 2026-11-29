package at.fhtw.evcharging.manager;

import at.fhtw.evcharging.model.Customer;
import at.fhtw.evcharging.model.PrepaidAccount;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Manages all registered customers of the network.
 */
public class CustomerManager {

    /** Simple email check: local part, "@", domain with at least one dot, no whitespace. */
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    private final List<Customer> customers = new ArrayList<>();

    /**
     * Registers a new customer with an automatically assigned ID (CU-001, CU-002, ...)
     * and a new prepaid account with a balance of 0.00.
     *
     * @throws IllegalArgumentException if the email is invalid or already registered
     */
    public Customer registerCustomer(String firstName, String lastName, String email) {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Invalid email address '" + (email == null ? "" : email) + "'");
        }
        if (findCustomerByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email '" + email + "' is already registered");
        }
        int number = customers.size() + 1;
        PrepaidAccount account = new PrepaidAccount(String.format("PA-%03d", number));
        Customer customer = new Customer(String.format("CU-%03d", number), firstName, lastName, email, account);
        customers.add(customer);
        return customer;
    }

    public List<Customer> getAllCustomers() {
        return Collections.unmodifiableList(customers);
    }

    /** Email addresses are compared case-insensitively. */
    public Optional<Customer> findCustomerByEmail(String email) {
        if (email == null) {
            return Optional.empty();
        }
        return customers.stream()
                .filter(customer -> customer.getEmail().equalsIgnoreCase(email.trim()))
                .findFirst();
    }
}
