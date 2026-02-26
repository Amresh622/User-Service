package com.amresh.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.amresh.customer.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}