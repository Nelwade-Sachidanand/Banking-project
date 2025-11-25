package com.example.demo.repository;

import com.example.demo.entity.ApprovedCustomer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminApprovedCustomer extends JpaRepository<ApprovedCustomer,Integer> {
}
