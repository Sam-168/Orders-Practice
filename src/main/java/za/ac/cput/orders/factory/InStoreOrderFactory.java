package za.ac.cput.orders.factory;

import za.ac.cput.orders.domain.InStoreOrder;
import za.ac.cput.orders.util.Helper;

import java.time.LocalDate;
import java.util.Date;
import java.util.UUID;

public class InStoreOrderFactory {

    public static InStoreOrder createInStoreOrder(double immediatePayment, String cashierName){
        if (Helper.isNullOrEmpty(cashierName)){
            throw new IllegalArgumentException("Cashier Name cannot be null or empty!");
        }
        if (immediatePayment <= 0){
            throw new IllegalArgumentException("Payment cannot be less than zero!");
        }
        return new InStoreOrder.Builder().setOrderId(generateOrderId())
                .setDate(new Date())
                .setStatus("CREATED")
                .setImmediatePayment(immediatePayment)
                .setCashierName(cashierName)
                .build();

    }
    private static String generateOrderId() {
        return "ORD-" + UUID.randomUUID().toString();
    }
}
