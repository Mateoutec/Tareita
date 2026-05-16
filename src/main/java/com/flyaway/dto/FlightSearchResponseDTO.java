package com.flyaway.dto;

import java.util.List;

public class FlightSearchResponseDTO {
    private List<FlightResponseDTO> flights;
    private Integer count;

    public FlightSearchResponseDTO() {
    }

    public FlightSearchResponseDTO(List<FlightResponseDTO> flights) {
        this.flights = flights;
        this.count = flights.size();
    }

    public List<FlightResponseDTO> getFlights() { return flights; }
    public void setFlights(List<FlightResponseDTO> flights) {
        this.flights = flights;
        this.count = flights == null ? 0 : flights.size();
    }
    public List<FlightResponseDTO> getResults() { return flights; }
    public List<FlightResponseDTO> getItems() { return flights; }
    public Integer getCount() { return count; }
    public void setCount(Integer count) { this.count = count; }
}
