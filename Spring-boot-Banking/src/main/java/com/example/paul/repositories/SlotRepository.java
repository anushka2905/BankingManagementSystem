package com.example.paul.repositories;

import com.example.paul.models.ServiceType;
import com.example.paul.models.Slot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface SlotRepository extends JpaRepository<Slot, Long> {
    List<Slot> findByDateAndServiceType(LocalDate date, ServiceType service);

    boolean existsByDateAndTimeAndServiceType(LocalDate date, LocalTime time, ServiceType service);
}
