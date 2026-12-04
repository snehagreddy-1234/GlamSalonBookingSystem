package com.glamsalon.controller;

import com.glamsalon.dto.BookingDto;
import com.glamsalon.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public BookingDto createBooking(@RequestBody BookingDto dto) {
        return bookingService.createBooking(dto);
    }

    @GetMapping
    public List<BookingDto> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @GetMapping("/user/{userId}")
    public List<BookingDto> getByUser(@PathVariable Long userId) {
        return bookingService.getBookingsByUser(userId);
    }
}