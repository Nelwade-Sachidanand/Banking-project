package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
public class CustomerRegistration {

    @Id
   @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;



    private String firstName;

    private String lastName;


    private String email;

    private String mobNo;

    private String panCard;

    private String adharCard;

    private String city;

    private int age;

    private String status;

    private LocalDate registractionDate;

    @OneToMany(mappedBy = "customerRegistration",cascade = CascadeType.ALL)
    @JsonManagedReference
    List<Address> address;

    @OneToOne(mappedBy = "customerRegistration1" ,cascade = CascadeType.ALL)
            @JsonManagedReference
    Account account;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobNo() {
        return mobNo;
    }

    public void setMobNo(String mobNo) {
        this.mobNo = mobNo;
    }

    public String getPanCard() {
        return panCard;
    }

    public void setPanCard(String panCard) {
        this.panCard = panCard;
    }

    public String getAdharCard() {
        return adharCard;
    }

    public void setAdharCard(String adharCard) {
        this.adharCard = adharCard;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public List<Address> getAddress() {
        return address;
    }

    public void setAddress(List<Address> address) {
        this.address = address;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public LocalDate getRegistractionDate() {
        return registractionDate;
    }

    public void setRegistractionDate(LocalDate registractionDate) {
        this.registractionDate = registractionDate;
    }

    @Override
    public String toString() {
        return "CustomerRegistration{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", mobNo='" + mobNo + '\'' +
                ", panCard='" + panCard + '\'' +
                ", adharCard='" + adharCard + '\'' +
                ", city='" + city + '\'' +
                ", age=" + age +
                ", status='" + status + '\'' +
                ", registractionDate=" + registractionDate +
                ", address=" + address +
                ", account=" + account +
                '}';
    }
}
