package at.fhtw.evcharging.steps;

import at.fhtw.evcharging.manager.CustomerManager;
import at.fhtw.evcharging.model.Customer;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Step definitions for the epic "Register account".
 */
public class CustomerSteps {

    private static final double DELTA = 0.001;

    private final TestContext context;
    private final CustomerManager customerManager;

    public CustomerSteps(TestContext context) {
        this.context = context;
        this.customerManager = context.getCustomerManager();
    }

    // ---------- Given ----------

    @Given("no customer with the email {string} is registered")
    public void noCustomerWithTheEmailIsRegistered(String email) {
        assertTrue(customerManager.findCustomerByEmail(email).isEmpty());
    }

    @Given("a customer with first name {string}, last name {string} and email {string} is registered")
    public void aCustomerIsRegistered(String firstName, String lastName, String email) {
        customerManager.registerCustomer(firstName, lastName, email);
    }

    // ---------- When ----------

    @When("the customer registers with first name {string}, last name {string} and email {string}")
    public void theCustomerRegisters(String firstName, String lastName, String email) {
        customerManager.registerCustomer(firstName, lastName, email);
    }

    @When("the customer tries to register with first name {string}, last name {string} and email {string}")
    public void theCustomerTriesToRegister(String firstName, String lastName, String email) {
        try {
            customerManager.registerCustomer(firstName, lastName, email);
        } catch (RuntimeException e) {
            context.setLastException(e);
        }
    }

    @When("the following customers register:")
    public void theFollowingCustomersRegister(List<Map<String, String>> rows) {
        for (Map<String, String> row : rows) {
            customerManager.registerCustomer(row.get("firstName"), row.get("lastName"), row.get("email"));
        }
    }

    // ---------- Then ----------

    @Then("a customer account exists for {string}")
    public void aCustomerAccountExistsFor(String email) {
        Customer customer = customerManager.findCustomerByEmail(email).orElseThrow(
                () -> new AssertionError("No customer registered with email " + email));
        assertTrue(customer.getAccount() != null, "Customer has no prepaid account");
    }

    @Then("the customer {string} is named {string}")
    public void theCustomerIsNamed(String email, String fullName) {
        assertEquals(fullName, customerManager.findCustomerByEmail(email).orElseThrow().getFullName());
    }

    @Then("the prepaid account of {string} has a balance of {double}")
    public void thePrepaidAccountHasABalanceOf(String email, double balance) {
        Customer customer = customerManager.findCustomerByEmail(email).orElseThrow();
        assertEquals(balance, customer.getAccount().getBalance(), DELTA);
    }

    @Then("the following customer accounts exist:")
    public void theFollowingCustomerAccountsExist(List<Map<String, String>> expectedRows) {
        List<Customer> customers = customerManager.getAllCustomers();
        assertEquals(expectedRows.size(), customers.size(), "Number of registered customers");
        for (int i = 0; i < expectedRows.size(); i++) {
            Map<String, String> expected = expectedRows.get(i);
            Customer actual = customers.get(i);
            assertEquals(expected.get("customerId"), actual.getCustomerId());
            assertEquals(expected.get("firstName"), actual.getFirstName());
            assertEquals(expected.get("lastName"), actual.getLastName());
            assertEquals(expected.get("email"), actual.getEmail());
            assertEquals(Double.parseDouble(expected.get("balance")), actual.getAccount().getBalance(), DELTA);
        }
    }

    @Then("{int} customer(s) is/are registered")
    public void customersAreRegistered(int count) {
        assertEquals(count, customerManager.getAllCustomers().size());
    }
}
