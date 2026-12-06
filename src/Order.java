import java.util.ArrayList;
import java.util.List;

/** Customer order. Aggregates customer, designer and services. */
public class Order {
    private static final double TAX_RATE = 0.10;
    private String orderNumber;
    private Studio studio;
    private Customer customer;
    private Designer designer;
    private List<DesignService> services;
    private DiscountStrategy discountStrategy;

    public Order(String orderNumber, Studio studio, Customer customer, Designer designer) {
        this.orderNumber = orderNumber;
        this.studio = studio;
        this.customer = customer;
        this.designer = designer;
        this.services = new ArrayList<>();
        this.discountStrategy = new NoDiscount("No discount");
    }

    public void addService(DesignService service) {
        services.add(service);
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public Studio getStudio() {
        return studio;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Designer getDesigner() {
        return designer;
    }

    public List<DesignService> getServices() {
        return services;
    }

    public DiscountStrategy getDiscountStrategy() {
        return discountStrategy;
    }

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        if (discountStrategy == null) {
            System.out.println("Discount strategy cannot be null. Value ignored.");
            return;
        }
        this.discountStrategy = discountStrategy;
    }

    public double getDiscount() {
        return discountStrategy.calculateDiscount(getSubtotal());
    }

    public double getSubtotal() {
        double sum = 0;
        for (DesignService s : services) {
            sum += s.getPrice();
        }
        return sum;
    }

    public double getTax() {
        return (getSubtotal() - getDiscount()) * TAX_RATE;
    }

    public double getTotal() {
        return getSubtotal() - getDiscount() + getTax();
    }
}
