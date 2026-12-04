package com.glamsalon.service;

import com.glamsalon.dto.BookingDto;
import com.glamsalon.entity.Bookings;
import com.glamsalon.repository.BookingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    @Autowired
    private BookingsRepository repository;

    public BookingDto createBooking(BookingDto dto) {
        Bookings b = new Bookings();
        b.setUserId(dto.getUserId());
        b.setServiceId(dto.getServiceId());
        b.setBookingDate(dto.getBookingDate());
        b.setBookingTime(dto.getBookingTime());
        b.setStatus("CONFIRMED");
        b.setTotalAmount(dto.getTotalAmount());
        Bookings saved = repository.save(b);
        dto.setId(saved.getId());
        dto.setStatus("CONFIRMED");
        return dto;
    }

    public List<BookingDto> getAllBookings() {
        return repository.findAll().stream().map(b -> {
            BookingDto d = new BookingDto();
            d.setId(b.getId());
            d.setUserId(b.getUserId());
            d.setServiceId(b.getServiceId());
            d.setBookingDate(b.getBookingDate());
            d.setBookingTime(b.getBookingTime());
            d.setStatus(b.getStatus());
            d.setTotalAmount(b.getTotalAmount());
            return d;
        }).collect(Collectors.toList());
    }

    public List<BookingDto> getBookingsByUser(Long userId) {
        return repository.findByUserId(userId).stream().map(b -> {
            BookingDto d = new BookingDto();
            d.setId(b.getId());
            d.setUserId(b.getUserId());
            d.setServiceId(b.getServiceId());
            d.setBookingDate(b.getBookingDate());
            d.setBookingTime(b.getBookingTime());
            d.setStatus(b.getStatus());
            d.setTotalAmount(b.getTotalAmount());
            return d;
        }).collect(Collectors.toList());
    }
}