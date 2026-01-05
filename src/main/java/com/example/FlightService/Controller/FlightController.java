package com.example.FlightService.Controller;

//import com.example.FlightService.DTO.CreateFlightDTO;
import com.example.FlightService.DTO.CreateFlightDTO;
import com.example.FlightService.DTO.SearchDTO;
import com.example.FlightService.Feign.PaymentService;
import com.example.FlightService.Model.FlightModel;
import com.example.FlightService.Model.FlightTierTemplate;
import com.example.FlightService.Repository.FlightRepo;
import com.example.FlightService.Service.AirportService;
import com.example.FlightService.Service.FlightService;
import com.netflix.discovery.converters.Auto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

//@CrossOrigin(origins = {"http://localhost:5173", "https://neon-shortbread-f02353.netlify.app"})
@RestController
@RequestMapping("/flights")
public class FlightController {

    @Autowired
    private FlightRepo repo;

    @Autowired
    private FlightService service;

    @Autowired
    private AirportService airportService;

    // ADMIN: CREATE FLIGHTS
    @PostMapping("/create")
//  @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> createFlights(@RequestBody CreateFlightDTO flight) {
        return service.create(flight);
    }

    @PostMapping("/getFlightClassLayout")
    public ResponseEntity<?> getFlightClassLayout(@RequestParam String aircraft, @RequestParam String className){
        return service.getFlightClassLayout(aircraft, className);
    }

    @PostMapping("/getAvailSeats")
    public ResponseEntity<?> getAvailableSeatsinFlight(@RequestParam int flightId, @RequestParam String className, @RequestParam String status){
        System.out.println("Req received to get avail seats");
        return service.getAvailableFlightSeats(flightId, className, status);
    }

    @PostMapping("/getFlightCapacity/{aircraftModel}")
    public ResponseEntity<?> getFlightCapacity(@PathVariable String aircraftModel){
        return service.getFlightCapacity(aircraftModel);
    }

    @GetMapping("/getFleetTemplate")
    public ResponseEntity<?> getFleetTemplate(){
        return service.getFleetTemplate();
    }

    @GetMapping("/getSeatPriceModifiers")
    public ResponseEntity<?> getSeatPriceModifiers(){
        return service.getSeatPriceModifiers();
    }

    @GetMapping("/check")
    public String check(){
        return "Up and Running";
    }

    // ADMIN: VIEW FLIGHTS
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/view")
    public ResponseEntity<List<FlightModel>> viewFlights() {

        return ResponseEntity.ok().body(service.view());
    }

    // ADMIN: SEND FLIGHT TIERS
//    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/getTiers")
    public ResponseEntity<Map<String, FlightTierTemplate>> getTiers(@RequestParam String className) {
        return service.getTiers(className);
    }


    // ADMIN: DELETE FLIGHTS
    @PostMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteFlights(@PathVariable int id) {

        return service.delete(id);
    }

    @PostMapping("/searchFlight")
    public ResponseEntity<?> searchFlights(@RequestBody SearchDTO dto) {
        System.out.println("Req received to searc flights");
        return service.checkAvail(dto);
    }

    // ADMIN: MODIFY THE FLIGHTS
    @PutMapping("/ModifyFlightRecord")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> modifyFlight(FlightModel updated) {
        return service.modify(updated);
    }


    @PutMapping("/updateSeats/{count}")
    public ResponseEntity<String> updateVacantSeats(@RequestParam int flightId, @PathVariable int count){
        System.out.println("Update seats reached");
        return service.updateSeatCount(flightId, count);
    }

    @PostMapping("/verifyFareDetails")
    public ResponseEntity<?> verifyFareDetails(@RequestParam int amount){
        // Make request to payment's controller and pass the amount
        System.out.println("Req received for payment order");
       return service.createOrder(amount);
    }

    @PostMapping("/SearchAirports")
    public ResponseEntity<?> searchAirportNames(@RequestParam String query){
        System.out.println("Airport search is hit " + query);
        return airportService.search(query);
    }

    @PostMapping("/getDates")
    public ResponseEntity<List<LocalDateTime>> getFlightDates(@RequestParam String from, @RequestParam String to){
       return service.getFlightDates(from, to);
    }

    @GetMapping("/getBaggageDetails")
    public ResponseEntity<?> getBaggageDetails(){
        return service.getBaggageDetails();
    }


}