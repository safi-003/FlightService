package com.example.FlightService.Repository;

//import com.example.FlightService.DTO.CreateFlightDTO;
import com.example.FlightService.DTO.CreateFlightDTO;
import com.example.FlightService.Model.FlightModel;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

@org.springframework.stereotype.Repository
public interface FlightRepo extends JpaRepository<FlightModel, Integer> {

    // SEARCH THE FLIGHTS BASED ON THE DATA
    @Query("SELECT f FROM FlightModel f WHERE f.departure = :departure" +
           " AND f.arrival = :arrival AND f.departureTime BETWEEN :start AND :end AND f.vacant >= :seats")
    @EntityGraph(attributePaths = {"flightClassList", "flightClassList.tiers"})
    public List<FlightModel> search( @Param("departure") String departure,
                                     @Param("arrival") String arrival,
                                     @Param("start") LocalDateTime start,
                                     @Param("end") LocalDateTime end,
                                     @Param("seats") int seats);


//    public FlightModel findByflightId(String FlightId);

    // GET DATES
    @Query("SELECT DISTINCT f.departureTime FROM FlightModel f WHERE f.departure = :departure and " +
            "f.arrival = :arrival ORDER BY f.departureTime")
    public List<LocalDateTime> findAvailableDates(@Param("departure") String dep, @Param("arrival") String arr);

//    @Query("SELECT f FROM FLIGHTMODEL f WHERE f.id = :id")
//    public FlightModel findById(@Param("id") int id);


}
