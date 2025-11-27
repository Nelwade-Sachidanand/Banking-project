package com.example.demo.repository;

import com.example.demo.entity.CEO_approved;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CEOapprovedRepository extends JpaRepository<CEO_approved,Integer> {
}
