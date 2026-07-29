package com.example.demo.serviceimp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Random;
import java.time.Duration;


import com.example.demo.Entity.Irfbtransaction;
import com.example.demo.service.Schedulerservice;

@Service
public class SchedulerserviceImp implements Schedulerservice{

	@Autowired
	public JdbcTemplate jdbcTemplate;
	
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
	
    @Override
    public ResponseEntity<List<Map<String, Object>>> getdataredis() {

        final String CACHE_KEY = "IR_FB_TRANSACTION::ALL";

        try {

            // 1. Redis check
            List<Map<String,Object>> cachedData =
                (List<Map<String,Object>>) redisTemplate
                .opsForValue()
                .get(CACHE_KEY);


            if (cachedData != null) {

                System.out.println("Fetched from Redis");

                return ResponseEntity.ok(cachedData);
            }


            // 2. Simulate slow database
            Thread.sleep(2000);


            // 3. Oracle query
            String sql = "select * from IR_FB_TRANSACTION";

            List<Map<String,Object>> data =
                    jdbcTemplate.queryForList(sql);


            // 4. Save Redis
            redisTemplate.opsForValue()
                    .set(
                        CACHE_KEY,
                        data,
                        Duration.ofMinutes(5)
                    );


            System.out.println("Fetched from Oracle & cached");

            return ResponseEntity.ok(data);


        } catch(Exception e) {

            System.out.println("exception is " + e);

            return ResponseEntity.internalServerError().build();
        }
    }
	
	
	


	@Override
	public ResponseEntity<List<Map<String, Object>>> getdata() {

	    try {

	        Thread.sleep(2000); // simulate slow database/API

	        String sql = "select * from IR_FB_TRANSACTION";

	        List<Map<String,Object>> data =
	                jdbcTemplate.queryForList(sql);

	        return ResponseEntity.ok(data);

	    } catch(Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.internalServerError().build();
	    }
	}
	
	@Override
	public void datadb() {
		System.out.println("aaa");
		try {
			Random random = new Random();
			int min=3000;
			
	        int totalCharge = 1000 + random.nextInt(4001)+min;
	        int status=random.nextInt(10);
		
		String sql = "INSERT INTO IR_FB_TRANSACTION (TRANSACTION_ID, TOTAL_CHARGE,STATUS) " +
	             "VALUES ((SELECT NVL(MAX(TRANSACTION_ID), 0) + 1 FROM IR_FB_TRANSACTION), ?,?)";

	jdbcTemplate.update(sql,totalCharge,status);

		
	}
		catch (Exception e) {
			System.out.println("exception is "+e);
		}
	
	
	}
	
	
}
