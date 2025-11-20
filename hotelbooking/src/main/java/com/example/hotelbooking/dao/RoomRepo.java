package com.example.hotelbooking.dao;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hotelbooking.model.*;
public interface RoomRepo  extends JpaRepository<Room,Long>{

}
