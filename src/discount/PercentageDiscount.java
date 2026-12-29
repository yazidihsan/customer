package discount;

public class PercentageDiscount implements Discount{
    private final double percentage;

    public PercentageDiscount ( double percentage ) {
        if(percentage < 0 || percentage > 100){
            throw new RuntimeException("Persentase diskon harus diantara 0-100.");
        }
        this.percentage = percentage;
    }

    @Override
    public double calculateDiscount ( double subTotal ) {
        return subTotal * (percentage / 100);
    }
}
