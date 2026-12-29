package service;

import model.Customer;
import payment.Payment;
import payment.Refundable;

public class PaymentService {

    public boolean processPayment( Customer customer, Payment payment ){
        if(customer == null || payment == null){
            throw new RuntimeException("Customer dan Payment tidak boleh kosong.");
        }
        boolean success = payment.pay(customer);

        if(!success){
            System.out.println("Pembayaran gagal : Saldo tidak mencukupi!");
            return false;
        }
        System.out.printf("Pembayaran berhasil sebesar %.2f%", payment.getAmount());
        return true;
    }

    public void processRefund(Customer customer, Payment payment){
        if(customer == null || payment == null){
            throw new RuntimeException("Customer dan Payment tidak boleh kosong.");
        }

        if(!(payment instanceof Refundable refundable )){
            throw new RuntimeException("Metode pembayaran ini tidak mendukung refund.");
        }

        refundable.refund(customer);
        System.out.printf("Refund berhasil dengan nominal %.2f%", payment.getAmount());
    }


}
