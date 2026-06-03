package za.ac.cput.orders.factory;

import za.ac.cput.orders.domain.InStoreOrder;
import za.ac.cput.orders.domain.OnlineOrder;
import za.ac.cput.orders.util.Helper;

import java.util.Date;
import java.util.UUID;

public class OnlineOrderFactory {
    public static OnlineOrder createOnlineOrder(String deliveryAddress,
                                                String shippingCode,
                                                double digitalPayment) {
        if (Helper.isNullOrEmpty(deliveryAddress)) {
            throw new IllegalArgumentException("deliveryAddress cannot be null or empty!");
        }
        if (Helper.isNullOrEmpty(shippingCode)) {
            throw new IllegalArgumentException("Shipping code cannot be null or empty!");
        }
        if (digitalPayment <= 0) {
            throw new IllegalArgumentException("payment cannot be less than zero");
        }
        return new OnlineOrder.Builder().setOrderId(generateOrderId())
                .setDate(new Date())
                .setStatus("CREATED")
                .setDeliveryAddress(deliveryAddress)
                .setShippingCode(shippingCode)
                .setDigitalPayment(digitalPayment)
                .build();
    }

    private static String generateOrderId() {
        return "ORD-" + UUID.randomUUID().toString();
    }
}


