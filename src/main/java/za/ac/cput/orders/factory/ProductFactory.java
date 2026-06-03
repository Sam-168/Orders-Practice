package za.ac.cput.orders.factory;

import za.ac.cput.orders.domain.Product;
import za.ac.cput.orders.util.Helper;

import java.util.UUID;

public class ProductFactory {
    public static Product createProduct(String productName, double price, int stockQuantity){

        if (Helper.isNullOrEmpty(productName)){
            throw new IllegalArgumentException("Product name cannot be null or empty!");
        }
        if (stockQuantity <= 0){
            throw new IllegalArgumentException("Stock quantity cannot be less than zero!");
        }
        if (price <= 0){
            throw new IllegalArgumentException("Product price cannot be less than zero!");
        }
        return new Product.Builder().setProductId(generateOrderId())
                .productName(productName)
                .price(price)
                .setStockQuantity(stockQuantity)
                .build();
    }
    private static String generateOrderId() {
        return "PRD-" + UUID.randomUUID().toString();
    }
}
