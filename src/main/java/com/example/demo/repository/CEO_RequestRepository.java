package com.example.demo.repository;

import com.example.demo.entity.CEO_Request;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CEO_RequestRepository extends JpaRepository<CEO_Request,Integer> {
}
