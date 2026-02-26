package com.amresh.customer.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.amresh.customer.entity.Hotel;
import com.amresh.customer.repository.HotelRepository;

@Service
public class HotelService {

    private final HotelRepository repository;

    // Constructor Injection (Manual)
    public HotelService(HotelRepository repository) {
        this.repository = repository;
    }

    public Hotel addHotel(Hotel hotel) {
        return repository.save(hotel);
    }

    public List<Hotel> getAllHotels() {
        return repository.findAll();
    }
}