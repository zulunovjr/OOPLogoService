/** A client who orders design services. */
public class Customer {
    private String fullName;
    private String phone;

    public Customer(String fullName, String phone) {
        this.fullName = fullName;
        this.phone = phone;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{12}")) {
            System.out.println("Invalid phone number. Value ignored.");
            return;
        }
        this.phone = phone;
    }
}
