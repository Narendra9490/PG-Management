package com.pgplatform.backend.room.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pgplatform.backend.room.dto.RoomRequest;
import com.pgplatform.backend.room.dto.RoomResponse;
import com.pgplatform.backend.room.service.RoomService;

@RestController
@RequestMapping("/api")
public class RoomController {

    @Autowired
    private RoomService roomService;

    // ==========================
    // OWNER APIs
    // ==========================

    @PostMapping("/owner/room/create/{pgId}")
    public String createRoom(
            @PathVariable Long pgId,
            @RequestBody RoomRequest request,
            Authentication authentication
    ) {

        return roomService.createRoom(
                pgId,
                request,
                authentication
        );
    }

    @GetMapping("/owner/room/{pgId}")
    public List<RoomResponse> getRoomsByPG(
            @PathVariable Long pgId,
            Authentication authentication
    ) {

        return roomService.getRoomsByPG(
                pgId,
                authentication
        );
    }

    @PutMapping("/owner/room/update/{pgId}/{roomId}")
    public String updateRoom(
            @PathVariable Long pgId,
            @PathVariable Long roomId,
            @RequestBody RoomRequest request,
            Authentication authentication
    ) {

        return roomService.updateRoom(
                pgId,
                roomId,
                request,
                authentication
        );
    }

    @DeleteMapping("/owner/room/delete/{pgId}/{roomId}")
    public String deleteRoom(
            @PathVariable Long pgId,
            @PathVariable Long roomId,
            Authentication authentication
    ) {

        return roomService.deleteRoom(
                pgId,
                roomId,
                authentication
        );
    }

    // ==========================
    // CUSTOMER APIs
    // ==========================

    @GetMapping("/customer/room/pg/{pgId}")
    public List<RoomResponse> getRoomsForCustomer(
            @PathVariable Long pgId
    ) {

        return roomService.getRoomsForCustomer(pgId);
    }
}