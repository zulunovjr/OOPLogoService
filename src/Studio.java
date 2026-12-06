/** The design studio issuing the receipt. */
public class Studio {
    private String name;
    private String city;

    public Studio(String name, String city) {
        this.name = name;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }
}
