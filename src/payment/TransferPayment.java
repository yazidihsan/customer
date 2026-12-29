package payment;

import model.Customer;

public class TransferPayment extends Payment implements Refundable {
    private boolean refunded = false;
    public TransferPayment(double amount){
        super(amount);
    }

    @Override
    public boolean pay( Customer customer ){
        if(customer.getBalance() < getAmount()){
            return false;
        }
        customer.reduceBalance(getAmount());
        setIsPaid(true);
        return true;
    }

    @Override
    public void refund ( Customer customer ) {
        if(isPaid()){
            throw new RuntimeException("Refund gagal: Pembayaran belum berhasil.");
        }

        if(refunded){
            throw new RuntimeException("Refund gagal: Transaksi sudah pernah di refund.");
        }

        customer.addBalance(getAmount());
        this.refunded = true;
    }
}
