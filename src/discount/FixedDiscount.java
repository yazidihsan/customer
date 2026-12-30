package discount;

import util.InputValueValidation;

public class FixedDiscount implements Discount{
    private final double amount;

    public FixedDiscount ( double amount ) {
        this.amount = InputValueValidation.requireNonNegative(amount,"Nominal diskon");
    }

    @Override
    public double calculateDiscount ( double subTotal ) {
        InputValueValidation.requireNonNegative(subTotal, "Subtotal");
        return amount;
    }
}
