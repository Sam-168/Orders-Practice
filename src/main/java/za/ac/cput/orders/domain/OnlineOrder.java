package za.ac.cput.orders.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.time.LocalDate;
import java.util.Date;

@Entity
@DiscriminatorValue("online")
public class OnlineOrder extends Order{
    private String deliveryAddress;
    private String shippingCode;
    private double digitalPayment;

    protected OnlineOrder(){};

    private OnlineOrder(Builder builder){
        this.orderId = builder.orderId;
        this.date = builder.date;
        this.status = builder.status;
        this.deliveryAddress = builder.deliveryAddress;
        this.shippingCode = builder.shippingCode;
        this.digitalPayment = builder.digitalPayment;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public String getShippingCode() {
        return shippingCode;
    }

    public double getDigitalPayment() {
        return digitalPayment;
    }
    public static class Builder{
        private String orderId;
        private Date date;
        private String status;
        private String deliveryAddress;
        private String shippingCode;
        private double digitalPayment;

        public Builder setOrderId(String orderId){
            this.orderId = orderId;
            return this;
        }
        public Builder setDate(Date date){
            this.date = date;
            return this;
        }
        public Builder setStatus(String status){
            this.status = status;
            return this;
        }
        public Builder setDeliveryAddress(String deliveryAddress){
            this.deliveryAddress = deliveryAddress;
            return this;
        }
        public Builder setShippingCode(String shippingCode){
            this.shippingCode = shippingCode;
            return this;
        }
        public Builder setDigitalPayment(double digitalPayment){
            this.digitalPayment = digitalPayment;
            return this;
        }
        public OnlineOrder build(){
            return new OnlineOrder(this);
        }
    }
}
