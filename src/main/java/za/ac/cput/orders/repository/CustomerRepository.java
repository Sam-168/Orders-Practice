package za.ac.cput.orders.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import za.ac.cput.orders.domain.Customer;
@Repository
public interface CustomerRepository extends JpaRepository<Customer, String> {
}
