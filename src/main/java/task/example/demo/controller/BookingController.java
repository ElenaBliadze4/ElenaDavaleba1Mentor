package task.example.demo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import task.example.demo.entity.Booking;
import task.example.demo.entity.TicketPool;
import task.example.demo.service.BookingService;

import java.util.List;
import java.util.Map;

@Tag(name="Booking",description = "biletebis shedzena/javshna")
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @Operation(summary = "axali event sheqmna", description = "axali event damateba ")
    @PostMapping("/events")
    public ResponseEntity<TicketPool> createEvent(@RequestBody Map<String, Object> request) {
        String name = (String) request.get("name");
        int totalTickets = (Integer) request.get("totalTickets");
        double price = ((Number) request.get("price")).doubleValue();

        TicketPool pool = bookingService.createEvent(name, totalTickets, price);
        return ResponseEntity.ok(pool);
    }
    @Operation(summary = "yvela event-is siis migheba",description = "yvela shesadzlo eventes sias abrunebs")
    @GetMapping("/events")
    public ResponseEntity<List<TicketPool>> getAllEvents() {
        return ResponseEntity.ok(bookingService.getAllEvents());
    }

    @Operation(summary = "eventze infos migheba",description = "id is mihedvit eventis info gamoaqvs")
    @GetMapping("/events/{id}")
    public ResponseEntity<TicketPool> getEvent(@PathVariable Long id) {
        TicketPool pool = bookingService.getEvent(id);
        if (pool == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(pool);
    }

    @Operation(summary = "javshna biletebis", description = "gvadzlevs sashualebas davjavshnot biletebi,schirdeba JWT tokeni")
    @PostMapping("/book")
    public ResponseEntity<?> bookTickets(@RequestBody Map<String, Object> request) {
        try {
            Long ticketPoolId = ((Number) request.get("eventId")).longValue();
            String username = (String) request.get("username");
            int quantity = (Integer) request.get("quantity");

            Booking booking = bookingService.bookTickets(ticketPoolId, username, quantity);
            return ResponseEntity.ok(booking);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @Operation(summary = "sia dabronilebis", description ="yvela momx sia. vinc iyida bileti")
    @GetMapping("/events/{id}/bookings")
    public ResponseEntity<List<Booking>> getBookings(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingsForEvent(id));
    }
}
