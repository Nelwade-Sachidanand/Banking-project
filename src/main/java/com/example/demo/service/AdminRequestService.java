package com.example.demo.service;

import com.example.demo.entity.Admin;
import com.example.demo.entity.AdminRequest;
import com.example.demo.entity.CustomerRegistration;

import java.util.List;

public interface AdminRequestService {


     List<AdminRequest> getAllPendingData();

     String approved(int id);

     String rejected(int id);


}
