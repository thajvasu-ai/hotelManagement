package com.example.hotelmanagement.service;

import com.example.hotelmanagement.entity.CustomerEntity;
import com.example.hotelmanagement.entity.RoomEntity;
import com.example.hotelmanagement.pojo.Customerpojo;
import com.example.hotelmanagement.pojo.Roompojo;
import com.example.hotelmanagement.repository.RoomRepositry;
import com.example.hotelmanagement.repository.customerRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Service
public class RoomService implements RoomInterface {

    @Autowired
    private RoomRepositry roomRepositry;

    public RoomEntity getRoomById(String roomId) {

        return roomRepositry.findById(roomId).orElseThrow(() -> new RuntimeException("Room not found"));
    }

    public List<RoomEntity> getAllRoom() {
        return roomRepositry.findAll();
    }

    public String createRoom (Roompojo room)
    {

        RoomEntity roomEntity = new RoomEntity(room.getRoomId(),room.getRoomNumber(),room.getRoomType(),
                room.getBedType(),room.getAcAvailable(),room.getSmokingAllowed(),
                room.getPricePerNight(),room.getRoomStatus());
        roomRepositry.save(roomEntity);

        return "Room record saved";
    }

    public String updateRoom (Roompojo room) {

        Optional<RoomEntity> opt =
                roomRepositry.findById(room.getRoomId());

        if (opt.isEmpty()) {
            return "Room not found";
        }

        RoomEntity roomEntity = new RoomEntity(room.getRoomId(),room.getRoomNumber(),room.getRoomType(),
                                               room.getBedType(),room.getAcAvailable(),room.getSmokingAllowed(),
                                               room.getPricePerNight(),room.getRoomStatus()
                                               );
        roomRepositry.save(roomEntity);

        return "Room record updated";
    }
    public String deleteRoom (String roomId)
    {
        if (!roomRepositry.existsById(roomId)) {
            return "Room not found";
        }
        roomRepositry.deleteById(roomId);
        return "Room record deleted";
    }
}
