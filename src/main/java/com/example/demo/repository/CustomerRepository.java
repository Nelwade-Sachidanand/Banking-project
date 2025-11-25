package com.example.demo.repository;

import com.example.demo.entity.CustomerRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerRegistration, Integer> {

    Optional<CustomerRegistration> findByFirstName(String first_name);


}
