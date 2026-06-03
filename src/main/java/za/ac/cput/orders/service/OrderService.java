package za.ac.cput.orders.service;

import org.springframework.stereotype.Service;
import za.ac.cput.orders.domain.InStoreOrder;
import za.ac.cput.orders.domain.Order;
import za.ac.cput.orders.domain.OrderRequest;
import za.ac.cput.orders.factory.InStoreOrderFactory;
import za.ac.cput.orders.factory.OnlineOrderFactory;
import za.ac.cput.orders.repository.OrderRepository;

import java.util.List;
@Service
public class OrderService implements IOrderService{

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository){

        this.orderRepository = orderRepository;
    }


    @Override
    public Order create(OrderRequest orderRequest) {
        Order order;
        if (orderRequest.getType().equalsIgnoreCase("instore")){
            order = InStoreOrderFactory.createInStoreOrder(orderRequest.getImmediatePayment(),
                    orderRequest.getCashierName());

        }else if (orderRequest.getType().equalsIgnoreCase("online")){
            order = OnlineOrderFactory.createOnlineOrder((orderRequest.getDeliveryAddress()),
                    orderRequest.getShippingCode(), orderRequest.getDigitalPayment());

        }else{
            throw new IllegalArgumentException("invalid order type");
        }
        return orderRepository.save(order);
    }

    @Override
    public Order read(String id) {

        return orderRepository.findById(id).orElse(null);
    }

    @Override
    public Order update(Order order) {
        if (order == null){
            return null;
        }
        return orderRepository.save(order);
    }

    @Override
    public void delete(String id) {

        orderRepository.deleteById(id);
    }

    @Override
    public List<Order> getAll() {
        return orderRepository.findAll();
    }
}
