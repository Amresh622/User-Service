package com.amresh.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.amresh.customer.entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
}