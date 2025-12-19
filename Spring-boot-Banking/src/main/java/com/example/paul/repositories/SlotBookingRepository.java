package com.example.paul.repositories;

import com.example.paul.models.SlotBooking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SlotBookingRepository extends JpaRepository<SlotBooking, Long> {

    List<SlotBooking> findByAccountNumber(String accountNumber);

}
