package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;
import java.util.Date;

@Entity
public class AdminRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int requestId;

    private String custName;

    private String custEmail;

    private String custMob;

    private LocalDate registerDate;

    private String status;

    private String action;


    public int getRequestId() {
        return requestId;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public String getCustName() {
        return custName;
    }

    public void setCustName(String custName) {
        this.custName = custName;
    }

    public String getCustEmail() {
        return custEmail;
    }

    public void setCustEmail(String custEmail) {
        this.custEmail = custEmail;
    }

    public String getCustMob() {
        return custMob;
    }

    public void setCustMob(String custMob) {
        this.custMob = custMob;
    }

    public LocalDate getRegisterDate() {
        return registerDate;
    }

    public void setRegisterDate(LocalDate registerDate) {
        this.registerDate = registerDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public AdminRequest( String custName, String custEmail, String custMob, LocalDate registerDate, String status, String action) {
        this.custName = custName;
        this.custEmail = custEmail;
        this.custMob = custMob;
        this.registerDate = registerDate;
        this.status = status;
        this.action = action;
    }

    public AdminRequest() {
    }

    @Override
    public String toString() {
        return "AdminRequest{" +
                "requestId=" + requestId +
                ", custName='" + custName + '\'' +
                ", custEmail='" + custEmail + '\'' +
                ", custMob='" + custMob + '\'' +
                ", registerDate=" + registerDate +
                ", status='" + status + '\'' +
                ", action='" + action + '\'' +
                '}';
    }
}
