package com.example.FlightService.Service;

//import com.example.FlightService.DTO.CreateFlightDTO;
import com.example.FlightService.DTO.CreateFlightDTO;
import com.example.FlightService.DTO.SearchDTO;
import com.example.FlightService.Feign.PaymentService;
import com.example.FlightService.Model.*;
import com.example.FlightService.Repository.FlightRepo;
import com.example.FlightService.Repository.FlightSeatRepo;
import com.example.FlightService.Templates.AircraftTemplate;
import com.example.FlightService.Templates.SeatPricingTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

@Service
public class FlightService {

    @Autowired
    private FlightRepo flightrepo;

    @Autowired
    private FlightSeatRepo flightSeatRepo;

    @Autowired
    private AircraftTemplate aircraftTemplate;

    @Autowired
    private SeatPricingTemplate seatPricingTemplate;

    @Autowired
    private PaymentService paymentService;

    // ADMIN: CREATE A FLIGHT
    public ResponseEntity<String> create(CreateFlightDTO flightInfo) {

        // Flight Details
        FlightModel flight = new FlightModel(flightInfo.getFlightModel());

        LinkedHashSet<FlightClass> flightClassList = new LinkedHashSet<>();
        LinkedHashSet<FlightTier> flightTierList = new LinkedHashSet<>();

        // Flight Classes
        for(FlightClass fc : flightInfo.getFlightClassList()) {
            FlightClass flightClass = new FlightClass(fc);
            flightClass.setFlight(flight);

            // Adding seats into DB as per the class layout in the aircraft

            aircraftTemplate.renderSeats(flight, flight.getAircraftModel(), flightClass.getClassName());

            flightClassList.add(flightClass);

            // Flight Tiers
            for(FlightTier ft: flightInfo.getFlightTierList()){

                FlightTier flightTier = new FlightTier(ft);

                if(flightTier.getClassName().equals(flightClass.getClassName())){
                    flightTier.setFlightClass(flightClass);
                    flightTier.setTierRank(flightTier.getTierName().getRank());

                    flightTierList.add(flightTier);
                }

                flightClass.setTiers(flightTierList);
            }

        }

        flight.setFlightClassList(flightClassList);

        flightrepo.save(flight);
        return new ResponseEntity<>("Flight created", HttpStatus.CREATED);
    }

    // VIEW ALL THE FLIGHTS
    public List<FlightModel> view(){
        return flightrepo.findAll();
    }

    // DELETE A FLIGHT
    public ResponseEntity<String> delete(int id){

        flightrepo.deleteById(id);

        return ResponseEntity.ok("Flight deleted successfully");
    }

    // SEARCH FOR FLIGHTS
    public ResponseEntity<?> checkAvail(SearchDTO search){

       System.out.println("Searching for flights "+ search.getDepDate() + search.getArrival());

       LocalDateTime start = search.getDepDate().atStartOfDay();
       LocalDateTime end = search.getDepDate().atTime(LocalTime.MAX);

       List<FlightModel> flights = flightrepo.search(search.getDeparture(), search.getArrival(), start, end, search.getSeats());

        if(flights.isEmpty()){
            System.out.println("No flights found");
            return new ResponseEntity<>(Collections.emptyList(), HttpStatus.OK);
        }

        System.out.println("The data is " + flights);
        return new ResponseEntity<>(flights, HttpStatus.OK);
    }


    // MODIFY FLIGHTS
    public ResponseEntity<String> modify(FlightModel updated){
        flightrepo.save(updated);
        return new ResponseEntity<>("Flight record updated", HttpStatus.OK);
    }

    public ResponseEntity<String> updateSeatCount(int flightId, int count){
        FlightModel flight = flightrepo.findById(flightId).orElseThrow(() -> new RuntimeException("Flight not found"));;

        flight.setVacant(flight.getVacant() - count);

        flightrepo.save(flight);

        return new ResponseEntity<>("Vacant seats updated", HttpStatus.ACCEPTED);
    }

    public ResponseEntity<List<LocalDateTime>> getFlightDates(String departure, String arrival) {

        List<LocalDateTime> dates = flightrepo.findAvailableDates(departure, arrival);

        if(dates.isEmpty()){
            return ResponseEntity.noContent().build();
        }

        System.out.println("Dates found are " + dates);

        return ResponseEntity.ok(dates);
    }

    public ResponseEntity<Map<String, FlightTierTemplate>> getTiers(String className) {
        Map<String, FlightTierTemplate> templates = FlightTierTemplate.classTiers(className);
        return ResponseEntity.ok(templates);
    }

    public ResponseEntity<?> getFlightClassLayout(String aircraft, String className) {

        Map<String, Object> aircraftClass = aircraftTemplate.getAircraftClass(aircraft, className);
        return ResponseEntity.ok(aircraftClass);
    }

    public ResponseEntity<?> getFlightCapacity(String aircraftModel) {
        return new ResponseEntity<>(aircraftTemplate.getFlightCapacity(aircraftModel), HttpStatus.OK);
    }

    public ResponseEntity<?> getAvailableFlightSeats(int flightId, String className, String status) {
        return new ResponseEntity<>(flightSeatRepo.getAvailableSeatsForFlightClass(flightId, className, status), HttpStatus.OK);
    }

    public ResponseEntity<?> getFleetTemplate(){
        return new ResponseEntity<>(aircraftTemplate.getAircraft_Template(), HttpStatus.OK);
    }

    public ResponseEntity<?> getSeatPriceModifiers() {
        return new ResponseEntity<>(seatPricingTemplate.getAllModifiers(), HttpStatus.OK);
    }

    public ResponseEntity<?> getBaggageDetails() {
        return new ResponseEntity<>(FlightTierTemplate.getBaggage(), HttpStatus.OK);
    }

    public ResponseEntity<?> createOrder(int amount) {

        return paymentService.createOrder(amount);
    }
}
