package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class CEO_Rejected {


    @Id
    private int requestId;

    private String custName;

    private String custEmail;

    private String custMob;

    private LocalDate rejectedDate;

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

    public LocalDate getApprovedDate() {
        return rejectedDate;
    }

    public void setApprovedDate(LocalDate rejectedDate) {
        this.rejectedDate = rejectedDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public CEO_Rejected(int requestId, String custName, String custEmail, String custMob, LocalDate rejectedDate, String status) {
        this.requestId = requestId;
        this.custName = custName;
        this.custEmail = custEmail;
        this.custMob = custMob;
        this.rejectedDate = rejectedDate;
        this.status = status;
    }

    public CEO_Rejected() {
    }

    @Override
    public String toString() {
        return "CEO_approved{" +
                "requestId=" + requestId +
                ", custName='" + custName + '\'' +
                ", custEmail='" + custEmail + '\'' +
                ", custMob='" + custMob + '\'' +
                ", approvedDate=" + rejectedDate +
                ", status='" + status + '\'' +
                '}';
    }
}

