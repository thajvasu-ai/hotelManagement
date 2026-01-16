package com.example.hotelmanagement.service;

import com.example.hotelmanagement.entity.RoomEntity;
import com.example.hotelmanagement.pojo.Roompojo;

import java.util.List;

public interface RoomInterface {
    RoomEntity getRoomById(String roomId);
    List<RoomEntity> getAllRoom();
    String createRoom (Roompojo room);
    String updateRoom (Roompojo room);
    String deleteRoom (String roomId);
}
