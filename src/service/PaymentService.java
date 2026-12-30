package service;

import model.Customer;
import payment.Payment;
import payment.Refundable;
import util.MoneyFormatter;

public class PaymentService {

    public void processPayment(Customer customer, Payment payment) {
        validateArgs(customer, payment);

        if (payment.isPaid()) {
            throw new IllegalArgumentException("Pembayaran sudah pernah diproses sebelumnya.");
//            return true;
        }

        boolean success = payment.pay(customer);
        if (!success) {
            throw new IllegalArgumentException("Pembayaran gagal: saldo tidak mencukupi.");
//            return false;
        }

        System.out.printf("Pembayaran berhasil sebesar %s%n", MoneyFormatter.format(payment.getAmount()));
        customer.showBalance();
//        return true;
    }

    public void processRefund(Customer customer, Payment payment) {
        validateArgs(customer, payment);

        if (!payment.isPaid()) {
            throw new IllegalStateException("Refund gagal: pembayaran belum berhasil.");
        }

        if (!(payment instanceof Refundable refundable)) {
            throw new IllegalStateException("Metode pembayaran ini tidak mendukung refund.");
        }

        refundable.refund(customer);
        System.out.printf("Refund berhasil sebesar %s%n", MoneyFormatter.format(payment.getAmount()));
        customer.showBalance();

    }

    private void validateArgs(Customer customer, Payment payment) {
        if (customer == null || payment == null) {
            throw new IllegalArgumentException("Customer dan payment tidak boleh null.");
        }
    }
}