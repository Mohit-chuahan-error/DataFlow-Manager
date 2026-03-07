package com.example.demo.service;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.example.demo.Entity.Irfbtransaction;

public interface Schedulerservice {

	void datadb();

	ResponseEntity<List<Map<String, Object>>>  getdata();

	ResponseEntity<List<Map<String, Object>>> getdataredis();

	

}
