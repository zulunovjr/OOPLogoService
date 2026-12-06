/** Base class for every service sold by the logo design studio. */
public abstract class DesignService implements Priceable {
    private String name;
    private double basePrice;

    public DesignService(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice < 0) {
            System.out.println("Price cannot be negative. Value ignored.");
            return;
        }
        this.basePrice = basePrice;
    }

    /** Each service describes its own details. */
    public abstract String getDetails();
}
