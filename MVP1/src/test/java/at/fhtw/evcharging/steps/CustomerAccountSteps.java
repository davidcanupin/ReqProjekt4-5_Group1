package at.fhtw.evcharging.steps;

import at.fhtw.evcharging.domain.Customer;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Step definitions for EP-03 Customer Account (US-12, US-13, US-16). */
public class CustomerAccountSteps {

    private final NetworkContext context;
    private Customer readCustomer;
    private List<Customer> readCustomers;

    public CustomerAccountSteps(NetworkContext context) {
        this.context = context;
    }

    @Given("the following Customers are registered:")
    public void theFollowingCustomersAreRegistered(List<Map<String, String>> rows) {
        for (Map<String, String> row : rows) {
            context.customerManager.addCustomer(new Customer(
                    Integer.parseInt(row.get("customerId")), row.get("name"), row.get("email")));
        }
    }

    @Given("no Customers are registered")
    public void noCustomersAreRegistered() {
        assertTrue(context.customerManager.getAllCustomers().isEmpty());
    }

    @When("the Customer registers with ID {int}, name {string} and E-Mail {string}")
    public void theCustomerRegisters(int customerId, String name, String email) {
        try {
            context.customerManager.addCustomer(new Customer(customerId, name, email));
        } catch (IllegalArgumentException e) {
            context.lastException = e;
        }
    }

    @Then("Customer {int} is registered with name {string}, E-Mail {string} and Balance {double}")
    public void customerIsRegistered(int customerId, String name, String email, double balance) {
        Customer customer = context.customerManager.getCustomer(customerId);
        assertCustomerAccount(customer, name, email, balance);
        assertEquals(customerId, customer.getCustomerId());
    }

    @Then("Customer {int} is not registered")
    public void customerIsNotRegistered(int customerId) {
        assertNull(context.customerManager.getCustomer(customerId));
    }

    @When("the Customer reads Customer Account {int}")
    public void theCustomerReadsCustomerAccount(int customerId) {
        readCustomer = context.customerManager.getCustomer(customerId);
    }

    @Then("the Customer sees name {string}, E-Mail {string} and Balance {double}")
    public void theCustomerSeesAccount(String name, String email, double balance) {
        assertCustomerAccount(readCustomer, name, email, balance);
    }

    @Then("no Customer Account is found")
    public void noCustomerAccountIsFound() {
        assertNull(readCustomer);
    }

    @When("the Owner reads all Customers")
    public void theOwnerReadsAllCustomers() {
        readCustomers = context.customerManager.getAllCustomers();
    }

    @Then("the Owner sees {int} Customers")
    public void theOwnerSeesCustomers(int count) {
        assertEquals(count, readCustomers.size());
    }

    @Then("the Owner sees the Customers in this order:")
    public void theOwnerSeesCustomersInOrder(List<Map<String, String>> rows) {
        assertEquals(rows.size(), readCustomers.size());
        for (int i = 0; i < rows.size(); i++) {
            Map<String, String> row = rows.get(i);
            Customer customer = readCustomers.get(i);
            assertEquals(Integer.parseInt(row.get("customerId")), customer.getCustomerId());
            assertEquals(row.get("name"), customer.getName());
            assertEquals(row.get("email"), customer.getEmail());
        }
    }

    private void assertCustomerAccount(Customer customer, String name, String email, double balance) {
        assertNotNull(customer, "no Customer was found");
        assertEquals(name, customer.getName());
        assertEquals(email, customer.getEmail());
        assertEquals(balance, customer.getAccount().getBalance(), 0.001);
    }
}
