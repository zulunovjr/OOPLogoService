/** Business card design: price depends on number of sides. */
public class BusinessCardDesign extends DesignService {
    private boolean doubleSided;

    public BusinessCardDesign(String name, double basePrice, boolean doubleSided) {
        super(name, basePrice);
        this.doubleSided = doubleSided;
    }

    @Override
    public double getPrice() {
        return doubleSided ? getBasePrice() * 1.5 : getBasePrice();
    }

    @Override
    public String getDetails() {
        return doubleSided ? "double-sided print-ready file" : "single-sided print-ready file";
    }
}
