package at.technikum.evcharging;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public final class CustomerManager {
    private static final Pattern EMAIL = Pattern.compile("[^\\s@]+@[^\\s@.]+(?:\\.[^\\s@.]+)+");
    private final Map<String, Customer> customers = new LinkedHashMap<>();

    public Customer registerCustomer(String firstName, String lastName, String email) {
        String contact = RequiredText.clean(email, "Email");
        if (!EMAIL.matcher(contact).matches()) {
            throw new IllegalArgumentException("Invalid email address");
        }
        if (customers.values().stream().anyMatch(c -> c.email().equalsIgnoreCase(contact))) {
            throw new IllegalArgumentException("Email address already registered");
        }
        String first = RequiredText.clean(firstName, "First name");
        String last = RequiredText.clean(lastName, "Last name");
        String id = "CU" + (customers.size() + 1);
        Customer customer = new Customer(id, first, last, contact, PrepaidAccount.openFor(id));
        customers.put(id, customer);
        return customer;
    }

    public List<Customer> getAllCustomers() {
        return List.copyOf(customers.values());
    }

    public Customer findCustomer(String id) {
        Customer customer = customers.get(id);
        if (customer == null) {
            throw new IllegalArgumentException("Unknown customer ID: " + id);
        }
        return customer;
    }
}
