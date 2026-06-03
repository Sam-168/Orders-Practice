package za.ac.cput.orders.service;

import za.ac.cput.orders.domain.Customer;

import java.util.List;

public interface ICustomerService {
    Customer create(Customer customer);
    Customer read(String id);
    Customer update(Customer customer);
    void delete(String id);
    List<Customer> getAll();

}
