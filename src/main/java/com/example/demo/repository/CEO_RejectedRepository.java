package com.example.demo.repository;

import com.example.demo.entity.CEO_Rejected;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CEO_RejectedRepository extends JpaRepository<CEO_Rejected,Integer> {
}
