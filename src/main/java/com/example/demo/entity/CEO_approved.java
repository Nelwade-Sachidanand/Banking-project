package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class CEO_approved {

    @Id
    private int requestId;

    private String custName;

    private String custEmail;

    private String custMob;

    private LocalDate approvedDate;

    private String status;

    private String accountNO;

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
        return approvedDate;
    }

    public void setApprovedDate(LocalDate approvedDate) {
        this.approvedDate = approvedDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAccountNO() {
        return accountNO;
    }

    public void setAccountNO(String accountNO) {
        this.accountNO = accountNO;
    }

    public CEO_approved(int requestId, String custName, String custEmail, String custMob, LocalDate approvedDate, String status, String accountNO) {
        this.requestId = requestId;
        this.custName = custName;
        this.custEmail = custEmail;
        this.custMob = custMob;
        this.approvedDate = approvedDate;
        this.status = status;
        this.accountNO = accountNO;
    }

    public CEO_approved() {
    }

    @Override
    public String toString() {
        return "CEO_approved{" +
                "requestId=" + requestId +
                ", custName='" + custName + '\'' +
                ", custEmail='" + custEmail + '\'' +
                ", custMob='" + custMob + '\'' +
                ", approvedDate=" + approvedDate +
                ", status='" + status + '\'' +
                '}';
    }
}
