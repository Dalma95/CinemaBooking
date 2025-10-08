package com.example.CinemaBooking.service.implementation;

import com.example.CinemaBooking.model.dto.CinemaRoomDto;
import com.example.CinemaBooking.model.entities.CinemaRoom;
import com.example.CinemaBooking.service.CinemaRoomService;

public class CinemaRoomServiceImplementation implements CinemaRoomService {
    @Override
    public CinemaRoom createRoom(CinemaRoomDto cinemaRoomDto) {
        CinemaRoom room = new CinemaRoom();
        room.setName(cinemaRoomDto.getName());
        room.setRowsCount(cinemaRoomDto.getRowsCount());
        room.setRowsCount(cinemaRoomDto.getColsCount());
        return room;
    }
}
