package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;


import java.time.LocalDate;

@Entity
public class CEO_Request {

    @Id
    private int requestId;

    private String custName;

    private String custEmail;

    private String custMob;

    private LocalDate approvedDate;

    private String status;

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
        return approvedDate;
    }

    public void setRegisterDate(LocalDate registerDate) {
        this.approvedDate = registerDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public CEO_Request(int requestId, String custName, String custEmail, String custMob, LocalDate approvedDate, String status) {
        this.requestId = requestId;
        this.custName = custName;
        this.custEmail = custEmail;
        this.custMob = custMob;
        this.approvedDate = approvedDate;
        this.status = status;
    }

    public CEO_Request() {
    }

    @Override
    public String toString() {
        return "CEO_Request{" +
                "requestId=" + requestId +
                ", custName='" + custName + '\'' +
                ", custEmail='" + custEmail + '\'' +
                ", custMob='" + custMob + '\'' +
                ", registerDate=" + approvedDate +
                ", status='" + status + '\'' +
                '}';
    }
}
