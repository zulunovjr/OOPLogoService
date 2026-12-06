/** Brand guidelines document: price depends on number of pages. */
public class BrandGuidelines extends DesignService {
    private static final double PRICE_PER_PAGE = 10.0;
    private int pages;

    public BrandGuidelines(String name, double basePrice, int pages) {
        super(name, basePrice);
        this.pages = pages;
    }

    @Override
    public double getPrice() {
        return getBasePrice() + pages * PRICE_PER_PAGE;
    }

    @Override
    public String getDetails() {
        return pages + "-page brand book (colors, fonts, usage rules)";
    }
}
