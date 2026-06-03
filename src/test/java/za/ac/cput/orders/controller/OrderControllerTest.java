package za.ac.cput.orders.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import za.ac.cput.orders.domain.OnlineOrder;
import za.ac.cput.orders.domain.Order;
import za.ac.cput.orders.domain.OrderRequest;
import za.ac.cput.orders.service.OrderService;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderControllerTest {

    @InjectMocks
    private OrderController orderController;

    @Mock
    private OrderService orderService;

    private Order createTestOnlineOrder() {
        return new OnlineOrder.Builder()
                .setOrderId("1")
                .setDate(new Date())
                .setDeliveryAddress("123 Woodstock St")
                .setDigitalPayment(1255)
                .setStatus("CREATED")
                .setShippingCode("1028")
                .build();
    }

    @Mock
    private OrderRequest orderRequest;

    @Test
    void createOrder() {

        Order order = createTestOnlineOrder();

        when(orderService.create(orderRequest)).thenReturn(order);

        ResponseEntity<Order> response =
                orderController.createOrder(orderRequest);

        assertNotNull(response);
        assertEquals(200, response.getStatusCode().value());
        assertEquals(order, response.getBody());

        verify(orderService).create(orderRequest);
    }

    @Test
    void updateOrder() {

        Order order = createTestOnlineOrder();

        when(orderService.update(order)).thenReturn(order);

        Order updatedOrder =
                orderController.updateOrder(order);

        assertNotNull(updatedOrder);
        assertEquals("1", updatedOrder.getOrderId());

        verify(orderService).update(order);
    }

    @Test
    void findById() {

        Order order = createTestOnlineOrder();

        when(orderService.read("1")).thenReturn(order);

        Order foundOrder =
                orderController.findById("1");

        assertNotNull(foundOrder);
        assertEquals("1", foundOrder.getOrderId());

        verify(orderService).read("1");
    }

    @Test
    void deleteOrderById() {

        doNothing().when(orderService).delete("1");

        orderController.deleteOrderById("1");

        verify(orderService).delete("1");
    }
}