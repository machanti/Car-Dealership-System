package ordersystem.model;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private Long id;
    private OrderType orderType;
    private List<Item> items = new ArrayList<>();
    private double subtotal;
    private String deliveryAddress;

    public Order() {
    }

    public Order(Long id, OrderType orderType, List<Item> items, String deliveryAddress) {
        this.id = id;
        this.orderType = orderType;
        this.items = items;
        this.deliveryAddress = deliveryAddress;
        this.subtotal = calculateSubtotal();
    }

    public double calculateSubtotal() {
        double total = 0;

        if (items != null) {
            for (Item item : items) {
                total += item.getItemSubtotal();
            }
        }

        return total;
    }

    // getters and setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public OrderType getOrderType() {
        return orderType;
    }
    public void setOrderType(OrderType orderType) {
        this.orderType = orderType;
    }
    public List<Item> getItems() {
        return items;
    }
    public void setItems(List<Item> items) {
        this.items = items;
    }
    public double getSubtotal() {
        return subtotal;
    }
    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
    public String getDeliveryAddress() {
        return deliveryAddress;
    }
    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }
}


