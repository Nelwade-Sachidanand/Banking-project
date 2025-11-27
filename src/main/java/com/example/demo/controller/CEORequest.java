package com.example.demo.controller;

import com.example.demo.entity.CEO_Request;
import com.example.demo.service.CEOService;
import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/CEO")
public class CEORequest {

    @Autowired
    CEOService ceoService;

    @GetMapping("/pending")
   public  ResponseEntity<?> allPending(){
        List<CEO_Request> ceoRequests = ceoService.allPending();

        return ResponseEntity.ok().body(ceoRequests);

    }

    @PutMapping("/approved/{id}")
    public ResponseEntity<?> approved(@PathVariable int id){
        String approved = ceoService.approved(id);
        return ResponseEntity.ok().body(approved);
    }

    @DeleteMapping("/rejected/{id}")
    public ResponseEntity<?> rejected(@PathVariable int id){
        String rejected = ceoService.rejected(id);
        return ResponseEntity.ok().body(rejected);
    }



}
