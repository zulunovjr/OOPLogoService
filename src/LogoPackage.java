/** Logo design package: extra revisions are charged. */
public class LogoPackage extends DesignService {
    private static final double REVISION_FEE = 15.0;
    private static final int INCLUDED_REVISIONS = 3;
    private int revisions;
    private int conceptCount;

    public LogoPackage(String name, double basePrice, int conceptCount, int revisions) {
        super(name, basePrice);
        this.conceptCount = conceptCount;
        this.revisions = revisions;
    }

    public int getRevisions() {
        return revisions;
    }

    @Override
    public double getPrice() {
        int extra = Math.max(0, revisions - INCLUDED_REVISIONS);
        return getBasePrice() + extra * REVISION_FEE;
    }

    @Override
    public String getDetails() {
        return conceptCount + " concepts, " + revisions + " revisions";
    }
}
