/** A designer assigned to an order. */
public class Designer {
    private String name;
    private String specialty;

    public Designer(String name, String specialty) {
        this.name = name;
        this.specialty = specialty;
    }

    public String getName() {
        return name;
    }

    public String getSpecialty() {
        return specialty;
    }
}
