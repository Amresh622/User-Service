package com.amresh.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.amresh.customer.entity.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {
}
