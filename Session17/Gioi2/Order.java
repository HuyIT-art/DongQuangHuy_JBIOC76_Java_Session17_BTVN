package Session17.Gioi2;

import java.time.LocalDate;

public class Order {
    private int customerId;
    private LocalDate orderDate;
    private double totalAmount;

    public Order(int customerId, LocalDate orderDate, double totalAmount) {
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
    }

    public int getCustomerId() { return customerId; }
    public LocalDate getOrderDate() { return orderDate; }
    public double getTotalAmount() { return totalAmount; }
}