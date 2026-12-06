/** Prints the order receipt to the console. */
public class ReceiptPrinter {
    private int width;

    public ReceiptPrinter(int width) {
        this.width = width;
    }

    public void print(Order order) {
        String thick = "=".repeat(width);
        String thin = "-".repeat(width);
        System.out.println(order.getStudio().getName() + " (" + order.getStudio().getCity() + ")");
        System.out.println(thick);
        System.out.println("Order No: " + order.getOrderNumber());
        System.out.println("Customer: " + order.getCustomer().getFullName()
                + " (" + order.getCustomer().getPhone() + ")");
        System.out.println("Designer: " + order.getDesigner().getName()
                + " - " + order.getDesigner().getSpecialty());
        System.out.println(thin);
        for (DesignService s : order.getServices()) {
            System.out.printf("%-26s $%9.2f%n", s.getName(), s.getPrice());
            System.out.println("   " + s.getDetails());
        }
        System.out.println(thin);
        System.out.printf("%-27s $%9.2f%n", "Subtotal:", order.getSubtotal());
        System.out.printf("%-27s -$%8.2f%n", "Discount (" + order.getDiscountStrategy().getLabel() + "):", order.getDiscount());
        System.out.printf("%-27s $%9.2f%n", "Tax (10%):", order.getTax());
        System.out.printf("%-27s $%9.2f%n", "TOTAL:", order.getTotal());
        System.out.println(thick);
    }
}
