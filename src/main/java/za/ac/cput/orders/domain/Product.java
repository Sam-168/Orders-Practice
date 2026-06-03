package za.ac.cput.orders.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class Product {
    @Id
    private String productId;
    private String productName;
    private double price;
    private int stockQuantity;

    @OneToMany(mappedBy = "product")
    private List<OrderItem> orderItems;
    protected Product(){}
    private Product(Builder builder){
        this.productId = builder.productId;
        this.productName = builder.productName;
        this.price = builder.price;
        this.stockQuantity = builder.stockQuantity;
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public static class Builder{
        private String productId;
        private String productName;
        private double price;
        private int stockQuantity;

        public Builder setProductId(String productId){
            this.productId = productId;
            return this;
        }
        public Builder productName(String productName){
            this.productName = productName;
            return this;
        }
        public Builder price(double price){
            this.price = price;
            return this;
        }
        public Builder setStockQuantity(int stockQuantity){
            this.stockQuantity = stockQuantity;
            return this;
        }

        public Product build(){
            return new Product(this);
        }
    }
}
