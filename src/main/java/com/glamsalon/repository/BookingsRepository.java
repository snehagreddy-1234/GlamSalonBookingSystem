package com.glamsalon.repository;

import com.glamsalon.entity.Bookings;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingsRepository extends JpaRepository<Bookings, Long> {
    List<Bookings> findByUserId(Long userId);
}