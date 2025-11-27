package com.example.demo.service;

import com.example.demo.entity.CEO_Request;

import java.util.List;

public interface CEOService {

    List<CEO_Request> allPending();

    String approved(int id);

    String rejected(int id);
}
