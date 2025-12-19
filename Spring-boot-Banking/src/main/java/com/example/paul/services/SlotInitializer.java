package com.example.paul.services;

import com.example.paul.models.ServiceType;
import com.example.paul.models.Slot;
import com.example.paul.repositories.ServiceTypeRepository;
import com.example.paul.repositories.SlotRepository;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class SlotInitializer {

    private final SlotRepository slotRepo;
    private final ServiceTypeRepository serviceRepo;

    public SlotInitializer(SlotRepository slotRepo, ServiceTypeRepository serviceRepo) {
        this.slotRepo = slotRepo;
        this.serviceRepo = serviceRepo;
    }

    @PostConstruct
    public void generateSlotsForNext7Days() {
        List<ServiceType> services = serviceRepo.findAll();
        if (services.isEmpty()) return;

        LocalDate today = LocalDate.now();

        for (int i = 0; i < 7; i++) {
            LocalDate date = today.plusDays(i);
            for (ServiceType service : services) {
                generateSlotsForService(date, service);
            }
        }
    }

    private void generateSlotsForService(LocalDate date, ServiceType service) {

        LocalTime start = LocalTime.of(10, 0);
        LocalTime end = LocalTime.of(17, 0);
        LocalTime time = start;

        while (time.isBefore(end)) {

            boolean exists = slotRepo.existsByDateAndTimeAndServiceType(date, time, service);
            if (!exists) {
                Slot slot = new Slot(date, time, service);
                slotRepo.save(slot);
            }

            time = time.plusMinutes(service.getDurationMinutes());
        }
    }
}
