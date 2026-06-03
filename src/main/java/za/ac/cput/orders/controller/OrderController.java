package za.ac.cput.orders.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.orders.domain.Order;
import za.ac.cput.orders.domain.OrderRequest;
import za.ac.cput.orders.service.OrderService;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService){

        this.orderService = orderService;
    }
    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody OrderRequest orderRequest){
        Order order = orderService.create(orderRequest);
        return ResponseEntity.ok(order);
    }

    @PutMapping
    public Order updateOrder(@RequestBody Order order){
        return orderService.update(order);
    }
    @GetMapping("/{id}")
    public Order findById(@PathVariable String id){

        return orderService.read(id);
    }
    @DeleteMapping("/{id}")
    public void deleteOrderById(@PathVariable String id){

        orderService.delete(id);
    }


}
