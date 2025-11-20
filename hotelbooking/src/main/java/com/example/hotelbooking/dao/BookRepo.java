package com.example.hotelbooking.dao;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.hotelbooking.model.*;
public interface BookRepo extends JpaRepository<Booking,Long> {

    @Query("SELECT b FROM Booking b WHERE b.room.id = :roomId AND b.status = 'BOOKED' " +
            "AND ((:startDate BETWEEN b.checkInDate AND b.checkOutDate) OR " +
            "(:endDate BETWEEN b.checkInDate AND b.checkOutDate) OR " +
            "(b.checkInDate BETWEEN :startDate AND :endDate))")
     List<Booking> findConflictingBookings(@Param("roomId") Long roomId,
                                           @Param("startDate") LocalDate startDate,
                                           @Param("endDate") LocalDate endDate);

	
}
