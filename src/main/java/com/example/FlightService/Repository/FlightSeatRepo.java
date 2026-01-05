package com.example.FlightService.Repository;

import com.example.FlightService.Model.FlightModel;
import com.example.FlightService.Model.FlightSeatModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FlightSeatRepo extends JpaRepository<FlightSeatModel, Integer> {

    // Getting list of seat numbers for a specific flight and specific class
    @Query("SELECT fs.seatNumber from FlightSeatModel fs WHERE fs.flight.id = :flightId AND fs.flightClass = :className AND fs.status = :status")
    public List<String> getAvailableSeatsForFlightClass(@Param("flightId") int flightId, @Param("className") String className, @Param("status") String status);

}
