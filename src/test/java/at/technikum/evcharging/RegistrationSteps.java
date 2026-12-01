package at.technikum.evcharging;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import java.util.*;

import static org.assertj.core.api.Assertions.*;

public class RegistrationSteps {
    private final CustomerManager registry = new CustomerManager();
    private final Map<String, Map<String, String>> submittedById = new LinkedHashMap<>();
    private Customer original;
    private Throwable rejection;

    @When("the following customers register:")
    public void registerCustomers(DataTable details) {
        for (var row : details.asMaps()) {
            Customer customer = registry.registerCustomer(row.get("first name"), row.get("last name"), row.get("email"));
            submittedById.put(customer.id(), row);
        }
    }

    @Then("all {int} customers can be retrieved by ID with their submitted details")
    public void verifyCustomers(int count) {
        assertThat(registry.getAllCustomers()).hasSize(count);
        assertThat(submittedById).hasSize(count);
        submittedById.forEach((id, row) -> {
            assertThat(id).isNotBlank();
            Customer customer = registry.findCustomer(id);
            assertThat(customer.firstName()).isEqualTo(row.get("first name"));
            assertThat(customer.lastName()).isEqualTo(row.get("last name"));
            assertThat(customer.email()).isEqualTo(row.get("email"));
        });
    }

    @Then("each has a different prepaid account with a zero balance")
    public void verifyAccounts() {
        assertThat(registry.getAllCustomers()).extracting(c -> c.account().id())
                .doesNotHaveDuplicates().doesNotContainNull();
        assertThat(registry.getAllCustomers()).allSatisfy(c ->
                assertThat(c.account().balance()).isEqualByComparingTo("0.00"));
    }

    @Given("customer {string} {string} registered with {string}")
    public void registerOriginal(String first, String last, String email) {
        original = registry.registerCustomer(first, last, email);
    }

    @When("a/another customer tries to register with {string}")
    public void tryRegistration(String email) {
        rejection = catchThrowable(() -> registry.registerCustomer("Alex", "Winter", email));
    }

    @Then("registration is rejected and the original customer is the only one registered")
    public void verifyOriginal() {
        assertThat(rejection).isInstanceOf(IllegalArgumentException.class);
        assertThat(registry.getAllCustomers()).containsExactly(original);
    }

    @Then("registration is rejected and the customer registry is empty")
    public void verifyRejected() {
        assertThat(rejection).isInstanceOf(IllegalArgumentException.class);
        assertThat(registry.getAllCustomers()).isEmpty();
    }
}
