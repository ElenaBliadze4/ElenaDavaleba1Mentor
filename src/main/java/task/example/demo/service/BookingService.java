package task.example.demo.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import task.example.demo.entity.Booking;
import task.example.demo.entity.TicketPool;
import task.example.demo.repository.BookingRepository;
import task.example.demo.repository.TicketPoolRepository;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class BookingService {

    private final TicketPoolRepository ticketPoolRepository;
    private final BookingRepository bookingRepository;

    @Transactional
    public Booking bookTickets(Long ticketPoolId, String username, int quantity) {
        TicketPool pool = ticketPoolRepository.findByIdWithLock(ticketPoolId) // thread is gamosasworebeli
                .orElseThrow(() -> new RuntimeException("Event not found"));

        // Check availability
        if (pool.getAvailableTickets() < quantity) {
            throw new RuntimeException("Not enough tickets available. Requested: "
                    + quantity + ", Available: " + pool.getAvailableTickets());
        }

        // Simulate some processing delay (validation, fraud check, etc.)
        simulateProcessingDelay();

        // Update available tickets
        pool.setAvailableTickets(pool.getAvailableTickets() - quantity);
        ticketPoolRepository.save(pool);

        // Create booking
        Booking booking = new Booking(username, pool, quantity);
        return bookingRepository.save(booking);
    }

    public TicketPool createEvent(String name, int totalTickets, double price) {
        TicketPool pool = new TicketPool(name, totalTickets, price);
        return ticketPoolRepository.save(pool);
    }

    public TicketPool getEvent(Long id) {
        return ticketPoolRepository.findById(id).orElse(null);
    }

    public List<Booking> getBookingsForEvent(Long ticketPoolId) {
        return bookingRepository.findByTicketPoolId(ticketPoolId);
    }

    public List<TicketPool> getAllEvents() {
        return ticketPoolRepository.findAll();
    }

    private void simulateProcessingDelay() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
