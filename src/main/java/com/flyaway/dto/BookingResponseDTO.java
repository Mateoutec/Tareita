package com.flyaway.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.flyaway.model.Booking;

import java.time.Instant;

public class BookingResponseDTO {
    private String id;
    private Instant bookingDate;
    private String flightId;
    private String flightNumber;
    private String customerId;
    private String customerFirstName;
    private String customerLastName;
    private String airlineName;
    private Instant estDepartureTime;
    private Instant estArrivalTime;

    public static BookingResponseDTO from(Booking booking) {
        BookingResponseDTO dto = new BookingResponseDTO();
        dto.id = String.valueOf(booking.getId());
        dto.bookingDate = booking.getBookingDate();
        dto.flightId = String.valueOf(booking.getFlight().getId());
        dto.flightNumber = booking.getFlight().getFlightNumber();
        dto.customerId = String.valueOf(booking.getCustomer().getId());
        dto.customerFirstName = booking.getCustomerFirstName();
        dto.customerLastName = booking.getCustomerLastName();
        dto.airlineName = booking.getFlight().getAirlineName();
        dto.estDepartureTime = booking.getFlight().getEstDepartureTime();
        dto.estArrivalTime = booking.getFlight().getEstArrivalTime();
        return dto;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Instant getBookingDate() { return bookingDate; }
    public void setBookingDate(Instant bookingDate) { this.bookingDate = bookingDate; }
    public String getFlightId() { return flightId; }
    public void setFlightId(String flightId) { this.flightId = flightId; }
    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getCustomerFirstName() { return customerFirstName; }
    public void setCustomerFirstName(String customerFirstName) { this.customerFirstName = customerFirstName; }
    public String getCustomerLastName() { return customerLastName; }
    public void setCustomerLastName(String customerLastName) { this.customerLastName = customerLastName; }
    public String getAirlineName() { return airlineName; }
    public void setAirlineName(String airlineName) { this.airlineName = airlineName; }
    public Instant getEstDepartureTime() { return estDepartureTime; }
    public void setEstDepartureTime(Instant estDepartureTime) { this.estDepartureTime = estDepartureTime; }
    public Instant getEstArrivalTime() { return estArrivalTime; }
    public void setEstArrivalTime(Instant estArrivalTime) { this.estArrivalTime = estArrivalTime; }

    @JsonProperty("customerName")
    public String getCustomerName() { return customerFirstName + " " + customerLastName; }
}
