package com.example.hotelbooking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.hotelbooking.model.*;
import com.example.hotelbooking.dao.*;
import java.util.*;

@Service
public class RoomService {

	@Autowired
	RoomRepo repo;
	
	public Room get1(Room r)
	{
		return repo.save(r);
	}
	public List<Room> get2()
	{
		return repo.findAll();
	}
	public Optional<Room> get(Long id) 
	{
		return repo.findById(id);
	}
	
	
	
	
	
	
}
