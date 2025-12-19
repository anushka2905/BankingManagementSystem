package com.example.paul.controllers;

import com.example.paul.models.ServiceType;
import com.example.paul.models.Slot;
import com.example.paul.models.SlotBooking;
import com.example.paul.repositories.ServiceTypeRepository;
import com.example.paul.repositories.SlotRepository;
import com.example.paul.repositories.SlotBookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/slots")
public class SlotBookingController {

    @Autowired
    private ServiceTypeRepository serviceTypeRepository;

    @Autowired
    private SlotRepository slotRepository;

    @Autowired
    private SlotBookingRepository slotBookingRepository;

    // ============================
    // GET ALL SERVICES
    // ============================
    @GetMapping("/services")
    public List<ServiceType> getServices() {
        return serviceTypeRepository.findAll();
    }

    // ============================
    // GET SLOTS BY DATE (converted to LocalDate)
    // ============================
    @GetMapping("/{serviceId}/{date}")
    public List<Slot> getSlots(
            @PathVariable Long serviceId,
            @PathVariable String date
    ) {
        LocalDate selectedDate = LocalDate.parse(date);
        ServiceType service = serviceTypeRepository.findById(serviceId).orElse(null);

        if (service == null) return List.of();

        return slotRepository.findByDateAndServiceType(selectedDate, service);
    }

    // ============================
    // BOOK SLOT
    // ============================
    @PostMapping("/book")
    public ResponseEntity<?> book(@RequestBody SlotBooking booking) {

        Slot slot = slotRepository.findById(booking.getSlot().getId()).orElse(null);

        if (slot == null || slot.isBooked()) {
            return ResponseEntity.badRequest().body("Slot is already booked.");
        }

        slot.setBooked(true);
        slotRepository.save(slot);

        booking.setTokenNumber(UUID.randomUUID().toString().substring(0, 6));
        booking.setStatus("CONFIRMED");
        slotBookingRepository.save(booking);

        return ResponseEntity.ok("Slot booked successfully!");
    }

    // ============================
    // USER BOOKINGS
    // ============================
    @GetMapping("/my/{accountNumber}")
    public List<SlotBooking> getMyBookings(@PathVariable String accountNumber) {
        return slotBookingRepository.findByAccountNumber(accountNumber);
    }

    // ============================
    // MANUAL SLOT GENERATOR
    // ============================
    @PostMapping("/generate")
    public ResponseEntity<?> generateSlots(@RequestBody Map<String, String> req) {

        LocalDate date = LocalDate.parse(req.get("date"));
        Long serviceTypeId = Long.valueOf(req.get("serviceTypeId"));

        String start = req.get("startTime"); // "10:00"
        String end = req.get("endTime");     // "17:00"

        LocalTime startTime = LocalTime.parse(start);
        LocalTime endTime = LocalTime.parse(end);

        ServiceType type = serviceTypeRepository.findById(serviceTypeId).orElse(null);
        if (type == null) return ResponseEntity.badRequest().body("Invalid service type");

        int interval = type.getDurationMinutes();  // service-specific interval

        LocalTime time = startTime;

        while (time.isBefore(endTime)) {

            boolean exists = slotRepository.existsByDateAndTimeAndServiceType(date, time, type);
            if (!exists) {
                Slot slot = new Slot(date, time, type);
                slotRepository.save(slot);
            }

            time = time.plusMinutes(interval);
        }

        return ResponseEntity.ok("Slots generated successfully!");
    }
    
    @GetMapping("/bookings/all")
    public List<SlotBooking> getAllBookings() {
        return slotBookingRepository.findAll();
    }

}
