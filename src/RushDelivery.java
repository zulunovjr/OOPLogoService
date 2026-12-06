/** Decorator: wraps any design service and adds a rush-delivery surcharge. */
public class RushDelivery extends DesignService {
    private static final double SURCHARGE_RATE = 0.25;
    private DesignService wrappedService;
    private int deliveryDays;

    public RushDelivery(DesignService wrappedService, int deliveryDays) {
        super(wrappedService.getName() + " (Rush)", wrappedService.getBasePrice());
        this.wrappedService = wrappedService;
        this.deliveryDays = deliveryDays;
    }

    @Override
    public double getPrice() {
        return wrappedService.getPrice() * (1 + SURCHARGE_RATE);
    }

    @Override
    public String getDetails() {
        return wrappedService.getDetails() + ", rush delivery in " + deliveryDays + " days";
    }
}
