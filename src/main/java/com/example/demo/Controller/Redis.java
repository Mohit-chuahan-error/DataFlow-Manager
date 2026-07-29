package com.example.demo.Controller;

import java.time.LocalTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Irfbtransaction;
import com.example.demo.service.Schedulerservice;

@RestController
public class Redis {
	
	
	@Autowired
	public Schedulerservice schedulerservice;
	
@GetMapping("withoutredis")
public ResponseEntity<List<Map<String, Object>>>  data(){

     return   schedulerservice.getdata();
	
       
    }

	@GetMapping("withredis")
	public ResponseEntity<List<Map<String, Object>>>  dataredis(){
	
	     return   schedulerservice.getdataredis();
		
	       
	    }
{
	
}
}
