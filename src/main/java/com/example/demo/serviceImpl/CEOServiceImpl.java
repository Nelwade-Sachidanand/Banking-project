package com.example.demo.serviceImpl;

import com.example.demo.entity.CEO_Rejected;
import com.example.demo.entity.CEO_Request;
import com.example.demo.entity.CEO_approved;
import com.example.demo.entity.CustomerRegistration;
import com.example.demo.repository.CEO_RejectedRepository;
import com.example.demo.repository.CEO_RequestRepository;
import com.example.demo.repository.CEOapprovedRepository;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.service.CEOService;
import com.example.demo.service.GmailSenderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

@Service
public class CEOServiceImpl implements CEOService {

    @Autowired
    CEO_RequestRepository ceoRequestRepository;

    @Autowired
    CEOapprovedRepository ceOapprovedRepository;

    @Autowired
    GmailSenderService gmailSenderService;


    @Autowired
    CEO_RejectedRepository ceoRejectedRepository;

    @Autowired
    CustomerRepository customerRepository;

    @Override
    public List<CEO_Request> allPending() {
        List<CEO_Request> all = ceoRequestRepository.findAll();

        if(all.isEmpty()){
            throw new RuntimeException("There is no any pending records ");
        }else{
            return all;
        }
    }

    @Override
    public String approved(int id) {

        CEO_Request request = ceoRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer ID is not present"));

        Optional<CustomerRegistration> byId = customerRepository.findById(request.getRequestId());
        CustomerRegistration customerRegistration = byId.get();

        Random r=new Random();
        long number=10000000l+r.nextInt(9000000);
        customerRegistration.getAccount().setAccNumber("ICIC"+number);


        CEO_approved approved = new CEO_approved(
                request.getRequestId(),
                request.getCustName(),
                request.getCustEmail(),
                request.getCustMob(),
                LocalDate.now(),
                request.getStatus(),
                customerRegistration.getAccount().getAccNumber()

        );

        ceOapprovedRepository.save(approved);

        String password = UUID.randomUUID().toString().substring(0,8);
        String to = request.getCustEmail();
        String subject = "Your Bank Account Has Been Created Successfully";

        String body = "Dear " + request.getCustName() + ",\n\n" +
                "Your bank account has been successfully created.\n\n" +
                "Your Account Details:\n" +
                "Account Number: " + approved.getAccountNO() + "\n" +
                "Password: " + password + "\n\n" +
                "Please keep this information confidential.\n\n" +
                "Regards,\n" +
                "ICICI Bank";

        gmailSenderService.sendMail(to,subject,body);

        // Delete request from CEO_Request table
        ceoRequestRepository.delete(request);

        return "Customer approved successfully";
    }

    @Override
    public String rejected(int id) {

        Optional<CEO_Request> byId = ceoRequestRepository.findById(id);
        CEO_Request ceoRequest = byId.orElseThrow(() -> new RuntimeException("customer id is not present"));
        ceoRequest.setStatus("Rejected");

        CEO_Rejected rejected = new CEO_Rejected(
                ceoRequest.getRequestId(),
                ceoRequest.getCustName(),
                ceoRequest.getCustEmail(),
                ceoRequest.getCustMob(),
                LocalDate.now(),
                ceoRequest.getStatus()
        );

        ceoRejectedRepository.save(rejected);
        ceoRequestRepository.deleteById(ceoRequest.getRequestId());
        return "";
    }


}
