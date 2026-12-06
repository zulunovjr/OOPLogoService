public class Main {
    public static void main(String[] args) {
        Studio studio = new Studio("Pixel Mark Logo Studio", "Tashkent");
        Customer customer = new Customer("Aziz Karimov", "998901234567");

        // Setter demonstration (valid and invalid values)
        customer.setPhone("998931112233");
        customer.setPhone("123");


    }
}
