package com.example.hotelmanagement;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HotelmanagementApplication {

    public static Logger log = LoggerFactory.getLogger(HotelmanagementApplication.class);
	public static void main(String[] args){
        log.info("Application started main class");
		SpringApplication.run(HotelmanagementApplication.class, args);
	}

}
