package com.example.demo.Controller;

import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.Schedulerservice;

@RestController
public class SchedulerController {
	
	@Autowired
	public Schedulerservice schedulerservice;


	   //@Scheduled(fixedRate = 10000)
	    public String runTask() {
		   
	        System.out.println("Task executed at: " + LocalTime.now());
	        schedulerservice.datadb();
			return null;
	       
	    }
	
}
