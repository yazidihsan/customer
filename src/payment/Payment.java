package payment;

import model.Customer;

public abstract class Payment {
    protected final double amount;
    protected boolean paid = false;
    protected boolean refunded = false;

    protected Payment(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount < 0) {
            throw new IllegalArgumentException("Nominal pembayaran tidak boleh negatif.");
        }
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isPaid() {
        return paid;
    }

    public boolean isRefunded() {
        return refunded;
    }

    public abstract boolean pay(Customer customer);

    protected void executeRefund(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer tidak boleh null.");
        }
        if (!paid) {
            throw new IllegalStateException("Refund gagal: pembayaran belum berhasil.");
        }
        if (refunded) {
            throw new IllegalStateException("Refund gagal: transaksi sudah pernah di-refund.");
        }
        customer.addBalance(amount);
        this.refunded = true;
    }
}