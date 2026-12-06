public class Main {
    public static void main(String[] args) {
        Studio studio = new Studio("Pixel Mark Logo Studio", "Tashkent");
        Customer customer = new Customer("Aziz Karimov", "998901234567");
        Designer designer = new Designer("Dilnoza Yusupova", "Brand identity");

        // Setter demonstration (valid and invalid values)
        customer.setPhone("998931112233");
        customer.setPhone("123");

        // Creational pattern: Factory
        DesignServiceFactory factory = new DesignServiceFactory(1.0);
        DesignService logo = factory.createService("LOGO_PREMIUM");
        DesignService guidelines = factory.createService("BRAND_GUIDELINES");
        // Structural pattern: Decorator (rush delivery wraps business cards)
        DesignService cards = new RushDelivery(factory.createService("BUSINESS_CARDS"), 2);

        Order order = new Order("ORD-0001", studio, customer, designer);
        order.addService(logo);
        order.addService(guidelines);
        order.addService(cards);

        // Behavioural pattern: Strategy (discount chosen at runtime)
        DiscountStrategy loyalty = new PercentageDiscount("Loyalty", 10);
        DiscountStrategy none = new NoDiscount("No discount");
        order.setDiscountStrategy(loyalty);

        // Polymorphism: abstract-class and interface variables, runtime-dependent output
        System.out.println("Service details:");
        for (DesignService service : order.getServices()) {
            Priceable priceable = service;
            System.out.println("- " + service.getName() + ": " + service.getDetails()
                    + " -> $" + priceable.getPrice());
        }
        System.out.println();
        System.out.println("Discount strategies on a $100.00 subtotal:");
        DiscountStrategy[] strategies = {none, loyalty};
        for (DiscountStrategy strategy : strategies) {
            System.out.println("- " + strategy.getLabel() + ": $" + strategy.calculateDiscount(100.0));
        }
        System.out.println();

        new ReceiptPrinter(40).print(order);
    }
}
