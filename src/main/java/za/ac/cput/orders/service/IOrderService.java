package za.ac.cput.orders.service;

import za.ac.cput.orders.domain.Order;
import za.ac.cput.orders.domain.OrderRequest;

import java.util.List;

public interface IOrderService {
    Order create(OrderRequest order);
    Order read(String id);
    Order update(Order order);
    void delete(String id);
    List<Order> getAll();
}
