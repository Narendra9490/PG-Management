package com.pgplatform.backend.room.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pgplatform.backend.pg.entity.PG;
import com.pgplatform.backend.room.entity.Room;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByPg(PG pg);
    Optional<Room> findByIdAndPg(Long id, PG pg);
}