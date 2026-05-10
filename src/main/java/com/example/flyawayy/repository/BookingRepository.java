package com.example.flyawayy.repository;

import com.example.flyawayy.domain.Booking;
import com.example.flyawayy.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByCustomer(User customer);
}