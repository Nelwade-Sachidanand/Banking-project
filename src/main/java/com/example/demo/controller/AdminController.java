package com.example.demo.controller;

import com.example.demo.entity.AdminRequest;
import com.example.demo.entity.CustomerRegistration;
import com.example.demo.service.AdminRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    AdminRequestService adminRequestService;


    @GetMapping("/pending")
    ResponseEntity<?> getAllPendingData(){

        List<AdminRequest> allPendingData = adminRequestService.getAllPendingData();

        if(allPendingData.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("there is no any pending records");
        }else{
            return ResponseEntity.ok(allPendingData);
        }

    }

    @PutMapping("/approve/{id}")
    String approve(@PathVariable int id){
        String approved = adminRequestService.approved(id);
       return approved;
    }

    @DeleteMapping("/delete/{id}")
    ResponseEntity<String> rejected(@PathVariable int id){
        String rejected = adminRequestService.rejected(id);
        return  ResponseEntity.ok(rejected);
    }





}
