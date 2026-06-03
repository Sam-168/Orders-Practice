package za.ac.cput.orders.domain;

import java.util.Date;

public class OrderRequest {
    private String type;

    private Date date;
    private String status;

    private Double immediatePayment;
    private String cashierName;

    private String deliveryAddress;
    private String shippingCode;
    private Double digitalPayment;


    public Date getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public Double getImmediatePayment() {
        return immediatePayment;
    }

    public String getCashierName() {
        return cashierName;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public String getShippingCode() {
        return shippingCode;
    }

    public Double getDigitalPayment() {
        return digitalPayment;
    }

    public String getType() {
        return type;
    }
}
