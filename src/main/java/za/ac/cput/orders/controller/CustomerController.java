package za.ac.cput.orders.controller;

import org.springframework.web.bind.annotation.*;
import za.ac.cput.orders.domain.Customer;
import za.ac.cput.orders.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService){
        this.customerService = customerService;
    }
    @PostMapping
    public Customer create(@RequestBody Customer customer){
        return customerService.create(customer);
    }
    @GetMapping("/read/{id}")
    public Customer read(@PathVariable String id){
        return customerService.read(id);
    }
    @PutMapping
    public Customer update(Customer customer){
        return customerService.update(customer);
    }
    @DeleteMapping("/delete/{id}")
    public void delete(String id){
        customerService.delete(id);
    }
}
