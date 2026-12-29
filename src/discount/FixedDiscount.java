package discount;

public class FixedDiscount implements Discount{
    private final double amount;

    public FixedDiscount ( double amount ) {
        this.amount = amount;
    }

    @Override
    public double calculateDiscount ( double subTotal ) {
        return Math.min(subTotal,amount);
    }
}
