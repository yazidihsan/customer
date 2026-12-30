package service;

import discount.Discount;
import model.Cart;
import model.Customer;
import payment.CashPayment;
import payment.Payment;
import payment.TransferPayment;
import util.MoneyFormatter;

public class CheckoutService {
    private final PaymentService paymentService;

    public CheckoutService ( PaymentService paymentService ) {
        this.paymentService = paymentService;
    }

    public Payment checkout(
            Customer customer,
            Cart cart,
            Discount discount,
            String paymentMethod
    ){
        if (customer == null || cart == null) {
            throw new RuntimeException("Customer dan cart tidak boleh null.");
        }
        if (cart.getProducts().isEmpty()) {
            throw new RuntimeException("Keranjang belanja kosong.");
        }
        double subtotal = cart.calculateSubTotal();
        double discountAmount = discount == null ? 0.0 : Math.max(0.0, discount.calculateDiscount(subtotal));

        double finalAmount = Math.max(0.0,subtotal - discountAmount);
        Payment payment = createPayment(paymentMethod,finalAmount);
        paymentService.processPayment(customer, payment);
        boolean paid = payment.isPaid();
        System.out.println("=== RINGKASAN CHECKOUT ===");
        System.out.printf("Pelanggan  : %s%n", customer.getName());
        System.out.printf("Subtotal   : %s%n", MoneyFormatter.format(subtotal));
        System.out.printf("Diskon     : %s%n", MoneyFormatter.format(discountAmount));
        System.out.printf("Total Bayar: %s%n", MoneyFormatter.format(finalAmount));
        System.out.printf("Metode     : %s%n", paymentMethod);
        System.out.printf("Status     : %s%n", paid ? "BERHASIL" : "GAGAL");
        customer.showBalance();

        return payment;
    }

    private Payment createPayment(String paymentMethod, double amount){
        if(paymentMethod == null){
            throw new RuntimeException("Metode pembayaran tidak boleh kosong.");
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
