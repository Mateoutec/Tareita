package com.flyaway.service;

import com.flyaway.repository.BookingRepository;
import com.flyaway.repository.CustomerRepository;
import com.flyaway.repository.FlightRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CleanupService {
    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final CustomerRepository customerRepository;
    private final BookingEmailListener bookingEmailListener;
    private final JdbcTemplate jdbcTemplate;

    public CleanupService(BookingRepository bookingRepository, FlightRepository flightRepository,
                          CustomerRepository customerRepository, BookingEmailListener bookingEmailListener,
                          JdbcTemplate jdbcTemplate) {
        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
        this.customerRepository = customerRepository;
        this.bookingEmailListener = bookingEmailListener;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional
    public void cleanup() {
        bookingRepository.deleteAllInBatch();
        flightRepository.deleteAllInBatch();
        customerRepository.deleteAllInBatch();
        resetIdentity("bookings");
        resetIdentity("flights");
        resetIdentity("app_users");
        bookingEmailListener.deleteGeneratedEmails();
    }

    private void resetIdentity(String table) {
        try {
            jdbcTemplate.execute("ALTER TABLE " + table + " ALTER COLUMN id RESTART WITH 1");
        } catch (Exception ignored) {
        }
    }
}
