package com.amresh.customer.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.amresh.customer.entity.Hotel;
import com.amresh.customer.service.HotelService;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    private final HotelService service;

    // ✅ Manual Constructor Injection
    public HotelController(HotelService service) {
        this.service = service;
    }

    @PostMapping
    public Hotel createHotel(@RequestBody Hotel hotel) {
        return service.addHotel(hotel);
    }

    @GetMapping
    public List<Hotel> getHotels() {
        return service.getAllHotels();
    }
}