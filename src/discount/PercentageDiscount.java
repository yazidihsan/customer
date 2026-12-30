package discount;

import util.InputValueValidation;

public class PercentageDiscount implements Discount{
    private final double percentage;

    public PercentageDiscount ( double percentage ) {
        this.percentage = InputValueValidation.requirePercentage(percentage,"Persentase diskon");
    }

    @Override
    public double calculateDiscount ( double subTotal ) {
        double safeSubtotal = InputValueValidation.requireNonNegative(subTotal, "Subtotal");
        return safeSubtotal * (percentage / 100);
    }
}
