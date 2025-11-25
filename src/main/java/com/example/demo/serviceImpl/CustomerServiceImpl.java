package com.example.demo.serviceImpl;

import com.example.demo.entity.AdminRequest;
import com.example.demo.entity.CustomerRegistration;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.repository.AdminReepository;
import com.example.demo.repository.AdminRequestRepository;
import com.example.demo.service.GmailSenderService;
import org.apache.coyote.BadRequestException;
import org.hibernate.annotations.CurrentTimestamp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.service.CustomerService;
import org.springframework.web.server.ResponseStatusException;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.*;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    GmailSenderService gmailSenderService;

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    AdminRequestRepository adminRequestRepository;

    @Override
    public CustomerRegistration save(CustomerRegistration c) {

         c.setRegistractionDate(LocalDate.now());

        Random r=new Random();
        long number=10000000l+r.nextInt(9000000);
        c.getAccount().setAccNumber("ICIC"+number);

        if(c.getFirstName() == null || c.getFirstName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"invalid first name");
        }
        else if(c.getLastName()==null || c.getLastName().isBlank()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"invalid last name");
        }
        else if(c.getEmail()==null || c.getEmail().isBlank()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"invalid email address");
        }
        else if(c.getMobNo()==null || c.getMobNo().isBlank() || c.getMobNo().length()!=10){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"invalid mobile number");
        }
        else{
            String Subject="Bank Account Created Successfully";
            String text="dear "+c.getFirstName()+" "+c.getLastName()+", \nYour bank account has been successfully created.\n" +
                    "you will get accountNumber and Password soon..\n" +
                    "Thank you for choosing our bank.\n" +
                    "\n" +
                    "Best Regards,\n" +
                    "ICICIBank";
            CustomerRegistration saveCustomer = customerRepository.save(c);
            gmailSenderService.sendMail(c.getEmail(),Subject,text);
            AdminRequest request=new AdminRequest(saveCustomer.getFirstName(),saveCustomer.getEmail(),saveCustomer.getMobNo(),saveCustomer.getRegistractionDate(),saveCustomer.getStatus(),"None");
            adminRequestRepository.save(request);
            return saveCustomer;
        }


    }

    @Override
    public CustomerRegistration getById(int id) {
        Optional<CustomerRegistration> byId = customerRepository.findById(id);
        return byId.orElseThrow(()->new RuntimeException("customer Id is not present"));
    }

    @Override
    public CustomerRegistration getByName(String first_name) {
        Optional<CustomerRegistration> byName = customerRepository.findByFirstName(first_name);
        return byName.orElseThrow(()->new RuntimeException(first_name+" name is not exist"));
    }

    @Override
    public CustomerRegistration updateByID(int id, CustomerRegistration customer) {
        Optional<CustomerRegistration> byId = customerRepository.findById(id);
        CustomerRegistration c=byId.get();
        c.setAge(customer.getAge());
        c.setCity(customer.getCity());
        c.setFirstName(customer.getFirstName());

        return save(c);

    }

    @Override
    public List<CustomerRegistration> findAll() {
        List<CustomerRegistration> all = customerRepository.findAll();
        if (all.isEmpty()) {
            throw new RuntimeException("There is no customer present");
        }
        return all;
    }


    @Override
    public List<CustomerRegistration> findByCharacter(char c) {
        List<CustomerRegistration> all = customerRepository.findAll();
        List<CustomerRegistration> list= new ArrayList<CustomerRegistration>();
        for(CustomerRegistration record:all) {
            if (record.getFirstName().startsWith(Character.toString(c))) {
                list.add(record);
            }
        }
        return list;
    }

    @Override
    public void deleteByID(int id){
       CustomerRegistration customer = customerRepository.findById(id)
        .orElseThrow(()->new RuntimeException("customer id is invalid"));
        customerRepository.delete(customer);

    }

    @Override
    public void deleteAll(){
        if(customerRepository.count()==0){
            throw new RuntimeException("no records are present");
        }
        customerRepository.deleteAll();

    }
}