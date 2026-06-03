package za.ac.cput.orders.service;

import org.springframework.stereotype.Service;
import za.ac.cput.orders.domain.Customer;
import za.ac.cput.orders.factory.CustomerFactory;
import za.ac.cput.orders.repository.CustomerRepository;

import java.util.List;

@Service
public class CustomerService implements ICustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer create(Customer customer) {
        Customer customer1 = CustomerFactory.createCustomer(customer.getName().getFirstName(),
                customer.getName().getMiddleName(),
                customer.getName().getLastName(),
                customer.getEmail(),
                customer.getMobileNumber());

        return customerRepository.save(customer1);
    }

    @Override
    public Customer read(String id) {
        return null;
    }

    @Override
    public Customer update(Customer customer) {
        return null;
    }

    @Override
    public void delete(String id) {

    }

    @Override
    public List<Customer> getAll() {
        return List.of();
    }
}
