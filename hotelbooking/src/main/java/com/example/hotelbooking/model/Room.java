package com.example.hotelbooking.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Room {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
		private String number;  // room number
	    private String type;    // e.g. Single, Double, Suite
	    private Double price;
	    private Integer capacity;

	    public Room() {
		super();
		// TODO Auto-generated constructor stub
	}
		public Room(Long id, String number, String type, Double price, Integer capacity) {
		super();
		this.id = id;
		this.number = number;
		this.type = type;
		this.price = price;
		this.capacity = capacity;
	}


		public Long getId() {
		return id;
	}
	 public void setId(Long id) {
		 this.id = id;
	 }
	 public String getNumber() {
		 return number;
	 }
	 public void setNumber(String number) {
		 this.number = number;
	 }
	 public String getType() {
		 return type;
	 }
	 public void setType(String type) {
		 this.type = type;
	 }
	 public Double getPrice() {
		 return price;
	 }
	 public void setPrice(Double price) {
		 this.price = price;
	 }
	 public Integer getCapacity() {
		 return capacity;
	 }
	 public void setCapacity(Integer capacity) {
		 this.capacity = capacity;
	 }

	
}
