package com.example.demo.serviceImpl;

import com.example.demo.entity.*;
import com.example.demo.repository.*;
import com.example.demo.service.AdminRequestService;
import com.example.demo.service.GmailSenderService;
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

    @Autowired
    CEO_RequestRepository ceoRequestRepository;

    @Autowired
    GmailSenderService gmailSenderService;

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

        CEO_Request ceoRequest=new CEO_Request(approve.getApprovedId(),approve.getFirst_name(),approve.getEmail(),approve.getMobile(),approve.getApprovedDate(),approve.getStatus());
        ceoRequestRepository.save(ceoRequest);
        String to="nelwadesachin15@gmail.com";
        String subject="New Customer Approved by Admin – Pending CEO Review";
        String body="Dear CEO,\n" +
                "\n" +
                "A new customer has been approved by the admin.\n" +
                "\n" +
                "Customer Details:\n" +
                "Name:"+ceoRequest.getCustName()+
                "\nApproval Date:" +ceoRequest.getRegisterDate()+
                "\n" +
                "Please review the customer and take appropriate action.\n" +
                "\n" +
                "Regards,\n" +
                "Admin Team\n" +
                "ICICI Bank\n";
        gmailSenderService.sendMail(to,subject,body);

        adminRequestRepository.deleteById(idNotFound.getRequestId());


        return "Customer approved Successfully";
    }

    @Override
    public String rejected(int id) {

        Optional<AdminRequest> byId = adminRequestRepository.findById(id);
        AdminRequest idIsNotPresent = byId.orElseThrow(() -> new RuntimeException("id is not present"));
        idIsNotPresent.setStatus("Rejected");

        RejectedCustomer rejectedCustomer=new RejectedCustomer();
        rejectedCustomer.setId(idIsNotPresent.getRequestId());
        rejectedCustomer.setFirst_name(idIsNotPresent.getCustName());
        rejectedCustomer.setEmail(idIsNotPresent.getCustEmail());
        rejectedCustomer.setMobile(idIsNotPresent.getCustMob());
        rejectedCustomer.setRejectedDate(LocalDate.now());
        rejectedCustomer.setStatus(idIsNotPresent.getStatus());
        adminRejectedCustomer.save(rejectedCustomer);
        adminRequestRepository.deleteById(idIsNotPresent.getRequestId());
        return "customer rejected...!";
    }
}
