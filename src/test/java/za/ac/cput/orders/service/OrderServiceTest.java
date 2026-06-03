package za.ac.cput.orders.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import za.ac.cput.orders.domain.OnlineOrder;
import za.ac.cput.orders.domain.Order;
import za.ac.cput.orders.domain.OrderRequest;
import za.ac.cput.orders.repository.OrderRepository;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @InjectMocks
    private OrderService orderService;

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private OrderRequest orderRequest;

    private Order createTestOrder() {
        return new OnlineOrder.Builder()
                .setOrderId("1")
                .setDate(new Date())
                .setStatus("CREATED")
                .setDeliveryAddress("Cape Town")
                .setShippingCode("SHIP001")
                .setDigitalPayment(1000)
                .build();
    }

    @Test
    void createOnlineOrder() {

        Order savedOrder = createTestOrder();

        when(orderRequest.getType()).thenReturn("online");
        when(orderRequest.getDeliveryAddress()).thenReturn("Cape Town");
        when(orderRequest.getShippingCode()).thenReturn("SHIP001");
        when(orderRequest.getDigitalPayment()).thenReturn(1000.0);

        when(orderRepository.save(any(Order.class)))
                .thenReturn(savedOrder);

        Order result = orderService.create(orderRequest);

        assertNotNull(result);
        verify(orderRepository).save(any(Order.class));
    }

    @Test
    void createInvalidOrderType() {

        when(orderRequest.getType()).thenReturn("somethingElse");

        assertThrows(IllegalArgumentException.class,
                () -> orderService.create(orderRequest));

        verify(orderRepository, never()).save(any());
    }

    @Test
    void read() {

        Order order = createTestOrder();

        when(orderRepository.findById("1"))
                .thenReturn(Optional.of(order));

        Order result = orderService.read("1");

        assertNotNull(result);
        assertEquals("1", result.getOrderId());

        verify(orderRepository).findById("1");
    }

    @Test
    void readNotFound() {

        when(orderRepository.findById("99"))
                .thenReturn(Optional.empty());

        Order result = orderService.read("99");

        assertNull(result);

        verify(orderRepository).findById("99");
    }

    @Test
    void update() {

        Order order = createTestOrder();

        when(orderRepository.save(order))
                .thenReturn(order);

        Order result = orderService.update(order);

        assertNotNull(result);
        assertEquals("1", result.getOrderId());

        verify(orderRepository).save(order);
    }

    @Test
    void updateNullOrder() {

        Order result = orderService.update(null);

        assertNull(result);

        verify(orderRepository, never()).save(any());
    }

    @Test
    void delete() {

        doNothing().when(orderRepository).deleteById("1");

        orderService.delete("1");

        verify(orderRepository).deleteById("1");
    }

    @Test
    void getAll() {

        List<Order> orders = Arrays.asList(
                createTestOrder(),
                createTestOrder()
        );

        when(orderRepository.findAll())
                .thenReturn(orders);

        List<Order> result = orderService.getAll();

        assertNotNull(result);
        assertEquals(2, result.size());

        verify(orderRepository).findAll();
    }
}