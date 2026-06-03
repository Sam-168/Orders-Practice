package za.ac.cput.orders.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.time.LocalDate;
import java.util.Date;

@Entity
@DiscriminatorValue("in_store")
public class InStoreOrder extends Order{
    private double immediatePayment;
    private String cashierName;

    protected InStoreOrder(){}

    private InStoreOrder(Builder builder){
        this.orderId = builder.orderId;
        this.date = builder.date;
        this.status = builder.status;
        this.immediatePayment = builder.immediatePayment;
        this.cashierName = builder.cashierName;
    }

    public double getImmediatePayment() {
        return immediatePayment;
    }

    public String getCashierName() {
        return cashierName;
    }

    public static class Builder{
        private String orderId;
        private Date date;
        private String status;
        private double immediatePayment;
        private String cashierName;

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
        public Builder setImmediatePayment(double immediatePayment){
            this.immediatePayment = immediatePayment;
            return this;
        }
        public Builder setCashierName(String cashierName){
            this.cashierName = cashierName;
            return this;
        }
        public InStoreOrder build(){
            return new InStoreOrder(this);
        }
    }
}

