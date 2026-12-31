package service;

import discount.Discount;
import model.Cart;
import model.Customer;
import payment.CashPayment;
import payment.Payment;
import payment.TransferPayment;
import util.InputValueValidation;
import util.MoneyFormatter;

import java.util.Objects;

public class CheckoutService {
    private final PaymentService paymentService;

    public CheckoutService ( PaymentService paymentService ) {
        this.paymentService = Objects.requireNonNull(
                paymentService,
                "PaymentService tidak boleh null."
        );
    }

    public Payment checkout(
            Customer customer,
            Cart cart,
            Discount discount,
            String paymentMethod
    ){
        if (customer == null || cart == null) {
            throw new IllegalArgumentException("Customer dan cart tidak boleh null.");
        }
        if (cart.getItems().isEmpty()) {
            throw new IllegalArgumentException("Keranjang belanja kosong.");
        }
        double subtotal = InputValueValidation.requireNonNegative(cart.calculateSubTotal(),"Subtotal");
        double appliedDiscount = discount == null
                ? 0.0
                : InputValueValidation.requireNonNegative(discount.calculateDiscount(subtotal),"Diskon");

        // Diskon yang diterapkan & ditampilkan tidak boleh melebihi subtotal
        if (appliedDiscount > subtotal) {
            throw new IllegalArgumentException(
                    "Diskon tidak boleh melebihi subtotal."
            );
        }

        double finalAmount = subtotal - appliedDiscount;
        Payment payment = createPayment(paymentMethod,finalAmount);
        paymentService.processPayment(customer, payment);
        boolean paid = payment.isPaid();
        System.out.println("=== RINGKASAN CHECKOUT ===");
        System.out.printf("Pelanggan  : %s%n", customer.getName());
        System.out.printf("Subtotal   : %s%n", MoneyFormatter.format(subtotal));
        System.out.printf("Diskon     : %s%n", MoneyFormatter.format(appliedDiscount));
        System.out.printf("Total Bayar: %s%n", MoneyFormatter.format(finalAmount));
        System.out.printf("Metode     : %s%n", paymentMethod);
        System.out.printf("Status     : %s%n", paid ? "BERHASIL" : "GAGAL");
        customer.showBalance();

        return payment;
    }

    private Payment createPayment(String paymentMethod, double amount){
        if(paymentMethod == null || paymentMethod.isBlank()){
            throw new IllegalArgumentException("Metode pembayaran tidak boleh kosong.");
        }

        return switch (paymentMethod.trim().toUpperCase()){
            case "CASH" -> new CashPayment(amount);
            case "TRANSFER" -> new TransferPayment(amount);
            default -> throw new IllegalArgumentException(
                    "Metode pembayaran tidak dikenal: " + paymentMethod
            );
        };
    }
}
