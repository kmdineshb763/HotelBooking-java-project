package com.example.hotelbooking.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.hotelbooking.model.*;
import com.example.hotelbooking.service.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

	@Autowired
	BookService bs;
	@Autowired
	RoomService rs;
	@Autowired
	UserService us;
	

    @GetMapping("/register")
    public String showRegister() {
        return "register";
    }
    
    
    @PostMapping("/register")
    public String doRegister(@RequestParam String username, @RequestParam String password, Model model) {
        try {
            User user = us.register(username, password);
            model.addAttribute("msg", "Registration successful");
            return "login";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }

    @GetMapping("/login")
    public String showLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username, @RequestParam String password, HttpSession session, Model model) {
        try {
            User user = us.login(username, password);
            session.setAttribute("user", user);
            return "redirect:/";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "login";
        }
    }

	
    @GetMapping("/")
    public String viewRooms(Model model) {
        model.addAttribute("rooms", rs.get2());
        return "rooms"; // show all rooms with option to book
    }
    
    
    
    @GetMapping("/book/{rid}")
    public String showBookingForm(@PathVariable Long rid, Model model) {
        Optional<Room> room = rs.get(rid);
        model.addAttribute("room", room.get());
        if(room.isPresent())
        {
        Booking booking = new Booking();
        booking.setRoom(room.get()); // Set it early for the form
        model.addAttribute("booking", new Booking());
        }
        return "booking_form";
    }

    @PostMapping("/book")
    public String makeBooking(@ModelAttribute Booking b ,Model model) {
    	
    	try {
            bs.get11(b);
            return "redirect:/bookings";
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("room", b.getRoom());
            return "booking_form";
        }
    }

	
    @GetMapping("/bookings")
    public String viewBookings(Model model) {
        model.addAttribute("bookings", bs.get22());
        return "bookings";
    }
    
    @GetMapping("/cancel/{id}")
    public String cancelBooking(@PathVariable Long id) {
        bs.get33(id);
        return "redirect:/bookings";
    }


	
	
}
