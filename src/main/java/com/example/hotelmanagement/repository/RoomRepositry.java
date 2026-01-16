package com.example.hotelmanagement.repository;


import com.example.hotelmanagement.entity.RoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepositry  extends JpaRepository<RoomEntity, String> {
}
