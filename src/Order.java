import java.util.ArrayList;

public class Order {
    private int orderNumber;
    private CafeCustomer customer;
    private ArrayList<MenuItem> items;
    private boolean paid;

    private static int nextOrderNumber = 1;

    public Order(CafeCustomer customer) {
        this.orderNumber = nextOrderNumber;
        nextOrderNumber++;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.paid = false;
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public double calculateTotal() {
        double total = 0;

        for (MenuItem item : items) {
            total += item.getPrice();
        }

        return Math.round(total * 100.0) / 100.0;
    }

    public int countItems() {
        return items.size();
    }

    public void markAsPaid() {
        paid = true;
    }

    public static int getNextOrderNumber() {
        return nextOrderNumber;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderNumber=" + orderNumber +
                ", customer=" + customer +
                ", itemsCount=" + countItems() +
                ", total=" + calculateTotal() +
                ", paid=" + paid +
                '}';
    }
}