package com.miniolacollege.RideService.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.miniolacollege.RideService.models.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserId(Long userId);
}
