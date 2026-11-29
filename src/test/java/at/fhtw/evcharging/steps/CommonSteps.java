package at.fhtw.evcharging.steps;

import io.cucumber.java.en.Then;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Steps shared by several features, e.g. the verification of rejected requests.
 */
public class CommonSteps {

    private final TestContext context;

    public CommonSteps(TestContext context) {
        this.context = context;
    }

    @Then("^the (?:charging station|charger|status change|registration|request) is rejected with the message \"([^\"]*)\"$")
    public void theRequestIsRejectedWithTheMessage(String expectedMessage) {
        RuntimeException exception = context.getLastException();
        assertNotNull(exception, "Expected the request to be rejected, but it was accepted");
        assertInstanceOf(IllegalArgumentException.class, exception);
        assertEquals(expectedMessage, exception.getMessage());
    }
}
