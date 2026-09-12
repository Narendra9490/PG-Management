package com.pgplatform.backend.room.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.auth.repository.UserRepository;
import com.pgplatform.backend.pg.entity.PG;
import com.pgplatform.backend.pg.repository.PGRepository;
import com.pgplatform.backend.room.dto.RoomRequest;
import com.pgplatform.backend.room.dto.RoomResponse;
import com.pgplatform.backend.room.entity.Room;
import com.pgplatform.backend.room.repository.RoomRepository;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private PGRepository pgRepository;

    @Autowired
    private UserRepository userRepository;

    public String createRoom(
            Long pgId,
            RoomRequest request,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow();

        PG pg = pgRepository
                .findByIdAndOwner(pgId, owner)
                .orElseThrow(() ->
                        new RuntimeException("PG not found or you are not the owner")
                );

        Room room = new Room();

        room.setRoomNumber(request.getRoomNumber());
        room.setTotalBeds(request.getTotalBeds());
        room.setAvailableBeds(request.getAvailableBeds());
        room.setMonthlyRent(request.getMonthlyRent());

        room.setActive(true);
        room.setCreatedAt(LocalDateTime.now());

        room.setPg(pg);

        roomRepository.save(room);

        return "Room created successfully";
    }
    public List<RoomResponse> getRoomsByPG(
            Long pgId,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow();

        PG pg = pgRepository
                .findByIdAndOwner(pgId, owner)
                .orElseThrow(() ->
                        new RuntimeException("PG not found or you are not the owner")
                );

        List<Room> rooms = roomRepository.findByPg(pg);

        List<RoomResponse> response = new ArrayList<>();

        for (Room room : rooms) {

            response.add(
                    new RoomResponse(
                            room.getId(),
                            room.getRoomNumber(),
                            room.getTotalBeds(),
                            room.getAvailableBeds(),
                            room.getMonthlyRent()
                    )
            );
        }

        return response;
    }
    public String updateRoom(
            Long pgId,
            Long roomId,
            RoomRequest request,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow();

        PG pg = pgRepository
                .findByIdAndOwner(pgId, owner)
                .orElseThrow(() ->
                        new RuntimeException("PG not found or you are not the owner")
                );

        Room room = roomRepository
                .findByIdAndPg(roomId, pg)
                .orElseThrow(() ->
                        new RuntimeException("Room not found")
                );

        room.setRoomNumber(request.getRoomNumber());
        room.setTotalBeds(request.getTotalBeds());
        room.setAvailableBeds(request.getAvailableBeds());
        room.setMonthlyRent(request.getMonthlyRent());

        roomRepository.save(room);

        return "Room updated successfully";
    }
    public String deleteRoom(
            Long pgId,
            Long roomId,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow();

        PG pg = pgRepository
                .findByIdAndOwner(pgId, owner)
                .orElseThrow(() ->
                        new RuntimeException("PG not found or you are not the owner")
                );

        Room room = roomRepository
                .findByIdAndPg(roomId, pg)
                .orElseThrow(() ->
                        new RuntimeException("Room not found")
                );

        roomRepository.delete(room);

        return "Room deleted successfully";
    }
    public List<RoomResponse> getRoomsForCustomer(Long pgId) {

        PG pg = pgRepository.findById(pgId)
                .orElseThrow(() -> new RuntimeException("PG not found"));

        List<Room> rooms = roomRepository.findByPg(pg);

        List<RoomResponse> response = new ArrayList<>();

        for (Room room : rooms) {

            response.add(new RoomResponse(
                    room.getId(),
                    room.getRoomNumber(),
                    room.getTotalBeds(),
                    room.getAvailableBeds(),
                    room.getMonthlyRent()
            ));
        }

        return response;
    }
}