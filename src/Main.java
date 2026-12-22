public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Keyboard");
        products[0].setCategory("Electronics");
        products[0].setPrice(25000);

        products[1] = new Product(
                "Table", "Furniture", 65000);

        products[2] = new Product();
        products[2].setName("Pen");
        products[2].setCategory("Stationery");
        products[2].setPrice(500);

        products[3] = new Product(
                "Headphones", "Electronics", 32000);

        products[4] = new Product(
                "Jacket", "Clothing", 28000);

        System.out.println("PRODUCT MANAGEMENT SYSTEM");
        System.out.println();

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}

