public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Smartphone");
        products[0].setCategory("Mobile");
        products[0].setPrice(280000.0);

        products[1] = new Product("Espresso Machine", "Appliances", 145000.0);
        products[2] = new Product();
        products[2].setName("Running Shoes");
        products[2].setCategory("Sportswear");
        products[2].setPrice(42000.0);
        products[3] = new Product("Mechanical Keyboard", "Peripherals", 32000.0);
        products[4] = new Product("Desk Lamp", "Lighting", 12500.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i].toString());
        }
    }
}