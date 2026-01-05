package com.example.FlightService.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Entity
public class FlightModel {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    String aircraftModel;

    String airlines;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    LocalDateTime departureTime;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    LocalDateTime arrivalTime;

    String arrival;

    String departure;

    int vacant;

    int totalSeats;

    String stops;

    int basePrice;

    @OneToMany(mappedBy = "flight", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    Set<FlightClass> flightClassList = new LinkedHashSet<>();

    @OneToMany(mappedBy = "flight", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    Set<FlightSeatModel> flightSeatModelsList = new LinkedHashSet<>();

    public void addFlightClass(FlightClass flightClass){
        flightClassList.add(flightClass);
        flightClass.setFlight(this);
    }

    public FlightModel() {
    }

    public Set<FlightSeatModel> getFlightSeatModels() {
        return flightSeatModelsList;
    }

    public Set<FlightSeatModel> getFlightSeatModelsList() {
        return flightSeatModelsList;
    }

    public void setFlightSeatModelsList(LinkedHashSet<FlightSeatModel> flightSeatModelsList) {
        this.flightSeatModelsList = flightSeatModelsList;
    }

    public void addFlightSeatModels(FlightSeatModel flightSeatModels) {
        flightSeatModelsList.add(flightSeatModels);
        flightSeatModels.setFlight(this);
    }

    public FlightModel(FlightModel flightModel) {

        this.aircraftModel = flightModel.aircraftModel;
        this.airlines = flightModel.airlines;
        this.departureTime = flightModel.departureTime;
        this.arrivalTime = flightModel.arrivalTime;
        this.arrival = flightModel.arrival;
        this.departure = flightModel.departure;
        this.vacant = flightModel.vacant;
        this.totalSeats = flightModel.totalSeats;
        this.stops = flightModel.stops;
        this.basePrice = flightModel.basePrice;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAircraftModel() {
        return aircraftModel;
    }

    public void setAircraftModel(String aircraftModel) {
        this.aircraftModel = aircraftModel;
    }

    public String getAirlines() {
        return airlines;
    }

    public int getVacant() {
        return vacant;
    }

    public void setVacant(int vacant) {
        this.vacant = vacant;
    }

    public void setAirlines(String airlines) {
        this.airlines = airlines;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public String getStops() {
        return stops;
    }

    public void setStops(String stops) {
        this.stops = stops;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public String getArrival() {
        return arrival;
    }

    public void setArrival(String arrival) {
        this.arrival = arrival;
    }

    public String getDeparture() {
        return departure;
    }

    public void setDeparture(String departure) {
        this.departure = departure;
    }

    public int getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(int basePrice) {
        this.basePrice = basePrice;
    }

    public Set<FlightClass> getFlightClassList() {
        return flightClassList;
    }

    public void setFlightClassList(LinkedHashSet<FlightClass> flightClassList) {
        this.flightClassList = flightClassList;
    }
}
