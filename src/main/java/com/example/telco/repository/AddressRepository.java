package com.example.telco.repository;

import com.example.telco.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AddressRepository extends JpaRepository<Address, Long> {
    List<Address> findByCityContainingIgnoreCase(String city);
    List<Address> findByStreetContainingIgnoreCase(String street);
}
