/** Strategy: a fixed percentage is taken off the subtotal. */
public class PercentageDiscount implements DiscountStrategy {
    private String name;
    private double percent;

    public PercentageDiscount(String name, double percent) {
        this.name = name;
        this.percent = percent;
    }

    @Override
    public double calculateDiscount(double subtotal) {
        return subtotal * percent / 100.0;
    }

    @Override
    public String getLabel() {
        return name + " " + (int) percent + "%";
    }
}
