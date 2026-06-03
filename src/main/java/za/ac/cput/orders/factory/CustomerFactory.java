package za.ac.cput.orders.factory;

import za.ac.cput.orders.domain.Customer;
import za.ac.cput.orders.domain.Name;
import za.ac.cput.orders.domain.Order;
import za.ac.cput.orders.util.Helper;

import java.util.List;
import java.util.UUID;

public class CustomerFactory {

    public static Customer createCustomer(
                                          String firstName,
                                          String middleName,
                                          String lastName,
                                          String email,
                                          String mobileNumber){


        if (Helper.isNullOrEmpty(email)){
            throw new IllegalArgumentException("Email cannot be null or empty!");
        }
        if (Helper.isNullOrEmpty(mobileNumber)){
            throw new IllegalArgumentException("Mobile number cannot be null or empty!");
        }
        if (Helper.isNullOrEmpty(firstName)){
            throw new IllegalArgumentException("First name cannot be null or empty!");
        }
        if (Helper.isNullOrEmpty(middleName)){
            throw new IllegalArgumentException("Middle name cannot be null or empty!");
        }
        if (Helper.isNullOrEmpty(lastName)){
            throw new IllegalArgumentException("Last name cannot be null or empty!");
        }
//        if (orders.isEmpty()){
//            throw new IllegalArgumentException("A customer must have atleast one order");
//        }
        Name name = new Name.Builder().setFirstName(firstName)
                .setMiddleName(middleName)
                .setLastName(lastName)
                .build();

        return new Customer.Builder().setCustomerId(generateCustomerId())
                .setEmail(email)
                .setMobileNumber(mobileNumber)
                .setName(name)
                .build();
    }
    private static String generateCustomerId() {
        return "CUST-" + UUID.randomUUID().toString();
    }
}
