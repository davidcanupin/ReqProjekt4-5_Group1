package at.fhtw.evcharging.management;

import at.fhtw.evcharging.domain.Customer;

import java.util.ArrayList;
import java.util.List;

/** Management class for all Customers of the Charging Network (EP-03). */
public class CustomerManager {

    private final List<Customer> customers = new ArrayList<>();

    /** US-12: register a Customer and their Customer Account. */
    public void addCustomer(Customer customer) {
        if (getCustomer(customer.getCustomerId()) != null) {
            throw new IllegalArgumentException("Customer " + customer.getCustomerId() + " already exists");
        }
        for (Customer registered : customers) {
            if (registered.getEmail().equals(customer.getEmail())) {
                throw new IllegalArgumentException("E-Mail " + customer.getEmail() + " is already registered");
            }
        }
        customers.add(customer);
    }

    /** US-13: read a Customer Account. Returns null if the Customer does not exist. */
    public Customer getCustomer(int customerId) {
        for (Customer customer : customers) {
            if (customer.getCustomerId() == customerId) {
                return customer;
            }
        }
        return null;
    }

    /** US-16: read all Customers in registration order. */
    public List<Customer> getAllCustomers() {
        return List.copyOf(customers);
    }
}
