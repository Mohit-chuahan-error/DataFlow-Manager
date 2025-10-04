package com.example.demo.Controller;

import java.time.LocalTime;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SchedulerController {

	@GetMapping("/check")
	public String a() {
		return "let start";
	}

	   @Scheduled(fixedRate = 10000)
	  // @GetMapping("/checkK")
	    public String runTask() {
	        System.out.println("Task executed at: " + LocalTime.now());
	        return "mmm";
	    }
	
}
