package payment;

import model.Customer;

public class TransferPayment extends Payment implements Refundable {

    public TransferPayment(double amount) {
        super(amount);
    }

    @Override
    public boolean pay(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer tidak boleh null.");
        }
        if (paid) {
            throw new IllegalStateException(
                    "Pembayaran sudah pernah berhasil."
            );
        }
        if (amount == 0) {
            this.paid = true;
            return true;
        }
        if (customer.getBalance() < amount) {
            return false;
        }
        customer.reduceBalance(amount);
        this.paid = true;
        return true;
    }

    @Override
    public void refund(Customer customer) {
        executeRefund(customer);
    }
}