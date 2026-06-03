package za.ac.cput.orders.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name ="customers")
public class Customer {
    @Id
    private String customerId;
    @Embedded
    private Name name;
    private String email;
    private String mobileNumber;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private List<Order> orders;

    protected Customer(){}

    private Customer(Builder builder){
        this.customerId = builder.customerId;
        this.name = builder.name;
        this.email = builder.email;
        this.mobileNumber = builder.mobileNumber;

    }
    public String getCustomerId() {
        return customerId;
    }

    public Name getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public static class Builder{
        private String customerId;
        private Name name;
        private String email;
        private String mobileNumber;

        private List<Order> orders;

        public Builder setCustomerId(String customerId){
            this.customerId = customerId;
            return this;
        }
        public Builder setName(Name name){
            this.name = name;
            return this;
        }
        public Builder setEmail(String email){
            this.email = email;
            return this;
        }
        public Builder setMobileNumber(String mobileNumber){
            this.mobileNumber = mobileNumber;
            return this;
        }

        public Customer build() {
            return new Customer(this);
        }

    }


}
