package at.fhtw.evcharging.domain;

/** Customer of the Charging Network (EP-03). */
public class Customer {

    private final int customerId;
    private final String name;
    private final String email;
    private final CustomerAccount account;

    public Customer(int customerId, String name, String email) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name of Customer is required");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Valid E-Mail of Customer is required");
        }
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.account = new CustomerAccount();
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public CustomerAccount getAccount() {
        return account;
    }

    @Override
    public String toString() {
        return "Customer " + customerId + " - " + name + " (" + email + ")";
    }
}
