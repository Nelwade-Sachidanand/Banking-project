package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import org.springframework.boot.autoconfigure.cache.CacheType;

@Entity
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int accountId;

    private String accNumber;

    private String accountType;

    private double balance;

    @OneToOne(cascade = CascadeType.ALL)
    @JsonBackReference
    @JoinColumn(name = "fk_customerRegist")
    CustomerRegistration customerRegistration1;

    public String getAccNumber() {
        return accNumber;
    }

    public void setAccNumber(String accNumber) {
        this.accNumber = accNumber;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }



    public CustomerRegistration getCustomerRegistration1() {
        return customerRegistration1;
    }

    public void setCustomerRegistration1(CustomerRegistration customerRegistration1) {
        this.customerRegistration1 = customerRegistration1;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountId=" + accountId +
                ", accNumber='" + accNumber + '\'' +
                ", accountType='" + accountType + '\'' +
                ", balance=" + balance +
                ", customerRegistration1=" + customerRegistration1 +
                '}';
    }
}