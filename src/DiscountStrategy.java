/** Strategy interface: different ways of calculating a discount. */
public interface DiscountStrategy {
    double calculateDiscount(double subtotal);

    String getLabel();
}
