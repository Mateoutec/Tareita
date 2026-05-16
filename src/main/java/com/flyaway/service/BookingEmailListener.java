package com.flyaway.service;

import com.flyaway.event.BookingCreatedEvent;
import com.flyaway.model.Booking;
import com.flyaway.util.DateTimeUtil;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.stream.Stream;

@Component
public class BookingEmailListener {
    @EventListener
    public void handleBookingCreated(BookingCreatedEvent event) {
        Booking booking = event.getBooking();
        Path file = Path.of("flight_booking_email_" + booking.getId() + ".txt");
        String content = "Hello " + booking.getCustomerFirstName() + " " + booking.getCustomerLastName() + ",\n\n"
                + "Your booking was successful! \n\n"
                + "The booking is for flight " + booking.getFlight().getFlightNumber()
                + " with departure date of " + DateTimeUtil.iso(booking.getFlight().getEstDepartureTime())
                + " and arrival date of " + DateTimeUtil.iso(booking.getFlight().getEstArrivalTime()) + ".\n\n"
                + "The booking was registered at " + DateTimeUtil.iso(booking.getBookingDate()) + ".\n\n"
                + "Bon Voyage!\n"
                + "Fly Away Travel\n";
        try {
            Files.writeString(file, content, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not write booking email file", exception);
        }
    }

    public void deleteGeneratedEmails() {
        try (Stream<Path> files = Files.list(Path.of("."))) {
            files.filter(path -> path.getFileName().toString().startsWith("flight_booking_email_")
                            && path.getFileName().toString().endsWith(".txt"))
                    .forEach(path -> {
                        try {
                            Files.deleteIfExists(path);
                        } catch (IOException ignored) {
                        }
                    });
        } catch (IOException ignored) {
        }
    }
}
