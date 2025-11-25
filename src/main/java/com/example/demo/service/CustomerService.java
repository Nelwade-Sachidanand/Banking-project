package com.example.demo.service;

import com.example.demo.entity.CustomerRegistration;

import java.util.List;

public interface CustomerService {

     CustomerRegistration save(CustomerRegistration c);

     CustomerRegistration getById(int id);

     CustomerRegistration getByName(String first_name);

     CustomerRegistration updateByID(int id, CustomerRegistration customer);

     List<CustomerRegistration> findAll();

     List<CustomerRegistration> findByCharacter(char c);

     void deleteByID(int id);

     void deleteAll();


}
