package ordersystem.model;

public class TakeoutOrder extends Order {
    public TakeoutOrder() {
        super(OrderType.TAKEOUT);
    }

    @Override
    public String toString() {
        return "Order{" +
                "Order Type=" + getOrderType() + '\'' +
                "Items=" + '\'' +
                getItems() +
                '\'' + '}';

    }
}
