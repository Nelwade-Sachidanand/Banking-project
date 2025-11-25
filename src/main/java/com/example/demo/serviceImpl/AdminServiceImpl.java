package com.example.demo.serviceImpl;

import com.example.demo.entity.*;
import com.example.demo.repository.AdminApprovedCustomer;
import com.example.demo.repository.AdminReepository;
import com.example.demo.repository.AdminRejectedCustomer;
import com.example.demo.repository.AdminRequestRepository;
import com.example.demo.service.AdminRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminServiceImpl implements AdminRequestService {

    @Autowired
    AdminRequestRepository adminRequestRepository;

    @Autowired
    AdminApprovedCustomer adminApprovedCustomer;

    @Autowired
    AdminRejectedCustomer adminRejectedCustomer;

    @Override
    public List<AdminRequest> getAllPendingData() {
       List<AdminRequest> allRecords=adminRequestRepository.findAll();
       List<AdminRequest> pending=new ArrayList<>();
       for(AdminRequest a:allRecords){
           if(a.getStatus().equalsIgnoreCase("pending")){
              pending.add(a);
           }
       }
       return pending;
    }

    @Override
    public String approved(int id) {
        Optional<AdminRequest> byId = adminRequestRepository.findById(id);
        AdminRequest idNotFound = byId.orElseThrow(() -> new RuntimeException("id not found"));
        idNotFound.setStatus("approved");

        ApprovedCustomer approve=new ApprovedCustomer();
        approve.setApprovedId(idNotFound.getRequestId());
        approve.setFirst_name(idNotFound.getCustName());
        approve.setEmail(idNotFound.getCustEmail());
        approve.setMobile(idNotFound.getCustMob());
        approve.setApprovedDate(LocalDate.now());
        approve.setStatus(idNotFound.getStatus());

        adminApprovedCustomer.save(approve);

        adminRequestRepository.deleteById(idNotFound.getRequestId());


        return "Customer approved Successfully";
    }

    @Override
    public String rejected(int id) {

        Optional<AdminRequest> byId = adminRequestRepository.findById(id);
        AdminRequest idIsNotPresent = byId.orElseThrow(() -> new RuntimeException("id is not present"));
        idIsNotPresent.setStatus("Rejected");
        adminRequestRepository.deleteById(idIsNotPresent.getRequestId());
        RejectedCustomer rejectedCustomer=new RejectedCustomer();
        rejectedCustomer.setId(idIsNotPresent.getRequestId());
        rejectedCustomer.setFirst_name(idIsNotPresent.getCustName());
        rejectedCustomer.setEmail(idIsNotPresent.getCustEmail());
        rejectedCustomer.setMobile(idIsNotPresent.getCustMob());
        rejectedCustomer.setRejectedDate(LocalDate.now());
        rejectedCustomer.setStatus(idIsNotPresent.getStatus());
        adminRejectedCustomer.save(rejectedCustomer);
        return "customer rejected...!";
    }
}
