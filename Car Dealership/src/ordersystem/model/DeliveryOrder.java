package ordersystem.model;

public class DeliveryOrder extends Order{
    private String deliveryAddress;

    public DeliveryOrder(String deliveryAddress) {
        super(OrderType.DELIVERY);
        this.deliveryAddress = deliveryAddress;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    @Override
    public String toString() {
        return  "Order:\n" + "Order Type - " + getOrderType() + '\n' +
                "Address: " + '\n' + getDeliveryAddress() + '\n' +
                "Items: " + getItems();
    }
}
