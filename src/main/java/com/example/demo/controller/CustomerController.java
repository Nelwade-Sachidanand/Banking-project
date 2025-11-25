package com.example.demo.controller;

import com.example.demo.entity.CustomerRegistration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.CustomerService;
import java.util.List;

@RestController
@RequestMapping("/registration")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/save")
    public ResponseEntity<?> saveCustomer(@RequestBody CustomerRegistration customer) {
        customer.setStatus("pending");
        CustomerRegistration save = customerService.save(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(save);

    }

    @GetMapping("/get/{id}")
    public CustomerRegistration  getById(@PathVariable int id){

        return customerService.getById(id);
    }

    @GetMapping("/getName/{name}")
    public CustomerRegistration getByName(@PathVariable("name") String first_name){
        return customerService.getByName(first_name);
    }

    @PutMapping("update/{id}")
    public CustomerRegistration updateByID(@PathVariable int id,@RequestBody CustomerRegistration customer){
        CustomerRegistration customerRegistration = customerService.updateByID(id, customer);
        return customerRegistration;
    }

    @GetMapping("getAll")
    public List<CustomerRegistration> findAll(){
        List<CustomerRegistration> all = customerService.findAll();
        return all;
    }

    @GetMapping("getByCharacter/{c}")
    public ResponseEntity<?> findByCharacter(@PathVariable char c){
        List<CustomerRegistration> byCharacter = customerService.findByCharacter(c);
        if(byCharacter.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("no customer found starting with "+ c);
        }
        else{
            return ResponseEntity.ok(byCharacter);
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity deleteByID(@PathVariable int id){
        customerService.deleteByID(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("delete-all")
    public ResponseEntity<String> deleteAll(){
        customerService.deleteAll();
        return ResponseEntity.ok("All customer records deleted sucessifully");
    }
}
