/** Strategy: no discount is applied. */
public class NoDiscount implements DiscountStrategy {
    private String label;

    public NoDiscount(String label) {
        this.label = label;
    }

    @Override
    public double calculateDiscount(double subtotal) {
        return 0.0;
    }

    @Override
    public String getLabel() {
        return label;
    }
}
