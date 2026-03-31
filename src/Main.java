public class Main {
    public static void main(String[] args) {
        MenuItem m1 = new MenuItem("C-01", "Espresso", 9.0, "coffee");
        MenuItem m2 = new MenuItem("C-02", "Cappuccino", 13.5, "coffee");
        MenuItem m3 = new MenuItem("D-01", "Cheesecake", 16.0, "dessert");

        CafeCustomer customer = new CafeCustomer(100, "Julia", "Mazur", "j.mazur@mail.pl");

        Order order = new Order(customer);
        order.addItem(m1);
        order.addItem(m2);
        order.addItem(m3);

        System.out.println("=== CUSTOMER ===");
        System.out.println(customer);
        System.out.println(customer.getFullCustomerData());

        System.out.println();
        System.out.println("=== ORDER ===");
        System.out.println(order);
        System.out.println("Total value: " + order.calculateTotal());
        System.out.println("Number of items: " + order.countItems());
        System.out.println("Number of products created in the system: " + MenuItem.getProductCount());

        System.out.println();
        MenuItem espressoCopy = new MenuItem("C-01", "Espresso duplicate", 9.0, "coffee");
        System.out.println("Are the products equal? " + m1.equals(espressoCopy));

        System.out.println();
        CafeCustomer sameCustomer = new CafeCustomer(100, "Julia", "Mazur", "other@mail.com");
        System.out.println("Are the customers equal? " + customer.equals(sameCustomer));

        System.out.println();
        order.markAsPaid();
        System.out.println("=== ORDER AFTER PAYMENT ===");
        System.out.println(order);
    }
}