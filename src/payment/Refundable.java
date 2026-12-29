package payment;

import model.Customer;

public interface Refundable {

    void refund( Customer customer);
}
