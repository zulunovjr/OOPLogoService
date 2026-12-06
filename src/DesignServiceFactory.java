/** Factory: creates ready-made services from a catalogue code. */
public class DesignServiceFactory {
    private double rateMultiplier;

    public DesignServiceFactory(double rateMultiplier) {
        this.rateMultiplier = rateMultiplier;
    }

    public DesignService createService(String code) {
        switch (code) {
            case "LOGO_BASIC":
                return new LogoPackage("Logo Design Basic", 80.0 * rateMultiplier, 2, 2);
            case "LOGO_PREMIUM":
                return new LogoPackage("Logo Design Premium", 150.0 * rateMultiplier, 5, 5);
            case "BRAND_GUIDELINES":
                return new BrandGuidelines("Brand Guidelines", 50.0 * rateMultiplier, 8);
            case "BUSINESS_CARDS":
                return new BusinessCardDesign("Business Cards", 40.0 * rateMultiplier, true);
            default:
                throw new IllegalArgumentException("Unknown service code: " + code);
        }
    }
}
