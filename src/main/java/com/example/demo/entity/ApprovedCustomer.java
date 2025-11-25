package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class ApprovedCustomer {

    @Id
    private int approvedId;

    private String first_name;

    private String email;

    private String mobile;

    private LocalDate approvedDate;

    private String status;

    public int getApprovedId() {
        return approvedId;
    }

    public void setApprovedId(int approvedId) {
        this.approvedId = approvedId;
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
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

    @Override
    public String toString() {
        return "ApprovedCustomer{" +
                "approvedId=" + approvedId +
                ", first_name='" + first_name + '\'' +
                ", email='" + email + '\'' +
                ", mobile='" + mobile + '\'' +
                ", approvedDate=" + approvedDate +
                ", status='" + status + '\'' +
                '}';
    }
}
