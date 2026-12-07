# Logo Design Studio - Order Receipt (Java OOP project)

## Product type
A Java console application for a **logo design service**. It builds a customer order for design services and prints a receipt.

## Main features
- Order services: logo packages, brand guidelines and business card designs.
- Price each service by its own rules (extra logo revisions, number of brand-book pages, single/double-sided cards).
- Optional rush delivery surcharge (+25%) on any service.
- Discounts chosen at runtime (none or percentage-based).
- Customer, designer and studio details on every order.
- Receipt with line items, subtotal, discount, 10% tax and total.
- Validation in setters (invalid phone number or negative price is rejected).

## Design patterns
**Creational - Factory (`DesignServiceFactory`).**
The factory creates ready-made services from a catalogue code (e.g. `LOGO_PREMIUM`). Prices and package settings live in one place, so `Main` does not need to know constructor details or concrete classes, and new packages are easy to add.

**Structural - Decorator (`RushDelivery`).**
`RushDelivery` extends `DesignService` and wraps another service, adding the rush surcharge and delivery text. Any service can become a rush service without creating subclasses like "RushLogoPackage" and "RushBusinessCard", and the order treats it like any other service.

**Behavioural - Strategy (`DiscountStrategy`, `NoDiscount`, `PercentageDiscount`).**
Each discount rule sits in its own class behind one interface. `Order` calculates its discount through the current strategy, which can be swapped at runtime with `setDiscountStrategy`, so new discount rules do not require changing `Order`.

## OOP concepts used
- Abstract class `DesignService` and interfaces `Priceable`, `DiscountStrategy`.
- Inheritance: `LogoPackage`, `BrandGuidelines`, `BusinessCardDesign`, `RushDelivery` extend `DesignService`.
- Aggregation: `Order` holds a `Customer`, `Designer`, `Studio`, a list of services and a discount strategy.
- Polymorphism: `getDetails()`, `getPrice()` and `calculateDiscount()` are called through abstract/interface variables in `Main`.
- Encapsulation: private fields with getters and validating setters.

The class diagram is in `docs/class_diagram.png`.

## Project structure
```
src/   all Java source files (Main.java is the entry point)
src/resources  class diagram
```

## How to run
1. Open the project in IntelliJ IDEA (Java 11 or newer).
2. Make sure `src` is marked as the Sources Root.
3. Run `Main.main()`. The receipt is printed to the console.

## Notes and assumptions
- Prices are in US dollars. The sample data in `Main` is made up.
- Tax is 10% and is applied **after** the discount.
- Phone numbers must be exactly 12 digits (e.g. `998901234567`).
- Logo packages include 3 revisions; each extra revision costs $15.
- Brand guidelines cost $10 per page on top of the base price; double-sided cards cost 1.5x the base price.
- The program uses fixed sample data and does not read user input or save orders.

  ## Group Members and Git Contributions

| Student ID | GitHub Username |
|------------|-----------------|
| 20133      | ACTUAL_USERNAME |
| 20874      | ACTUAL_USERNAME |
| 24769      | ACTUAL_USERNAME |

The Git commit history documents the contributions
of each group member.
