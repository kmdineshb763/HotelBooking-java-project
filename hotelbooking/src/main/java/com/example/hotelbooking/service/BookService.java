package com.example.hotelbooking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.hotelbooking.model.*;

import jakarta.transaction.Transactional;

import com.example.hotelbooking.dao.*;
import java.util.*;
@Service
public class BookService {

	@Autowired
	BookRepo repo1;
	@Autowired
	RoomRepo repo2;
	
	@Transactional

	public Booking get11(Booking u)
	{
		 List<Booking> c = repo1.findConflictingBookings(
		            u.getRoom().getId(),
		            u.getCheckInDate(),
		            u.getCheckOutDate()
		        );
		 
	        if (!c.isEmpty()) {
	            throw new RuntimeException("Room is not available for the selected dates.");
	        }
	        u.setStatus("BOOKED");
            return repo1.save(u);
	}
	
	
	 public List<Booking> get22() {
	        return repo1.findAll();
	    }
	 
	 public void get33(Long id) {
	        Booking b = repo1.findById(id).orElseThrow();
	        b.setStatus("CANCELLED");
	        repo1.save(b);
	    }
	 
}
