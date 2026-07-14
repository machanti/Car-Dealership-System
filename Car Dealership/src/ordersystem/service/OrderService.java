package ordersystem.service;

import ordersystem.model.Order;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private List<Order> orders = new ArrayList<>();
    private Long nextId = 1L;

    public Order createOrder(Order order) {
        order.setId(nextId++);
        order.setSubtotal(order.calculateSubtotal());
        orders.add(order);
        return order;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public Optional<Order> getOrder(Long id) {
        return orders.stream()
                .filter(order -> order.getId().equals(id))
                .findFirst();
    }

    public Optional<Order> updateOrder(Long id, Order updatedOrder) {
        Optional<Order> existingOrderOptional = getOrder(id);

        if (existingOrderOptional.isPresent()) {
            Order existingOrder = existingOrderOptional.get();

            existingOrder.setOrderType(updatedOrder.getOrderType());
            existingOrder.setItems(updatedOrder.getItems());

            existingOrder.setDeliveryAddress(updatedOrder.getDeliveryAddress());
            existingOrder.setSubtotal(existingOrder.calculateSubtotal());

            return Optional.of(existingOrder);
        }

        return Optional.empty();
    }

    public boolean deleteOrder(Long id) {
        return orders.removeIf(order -> order.getId().equals(id));
    }
}
