package com.mona.data;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mona.models.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    // Add custom query methods if needed
}

