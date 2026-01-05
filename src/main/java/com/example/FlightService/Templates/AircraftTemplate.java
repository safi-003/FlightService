package com.example.FlightService.Templates;

import com.example.FlightService.Model.FlightModel;
import com.example.FlightService.Model.FlightSeatModel;
import com.example.FlightService.Repository.FlightSeatRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import java.util.*;

@Configuration
public class AircraftTemplate{

    @Autowired
    private FlightSeatRepo seatRepo;

    static Map<String, Object> aircraft_Template = new HashMap<>();

    // Seating layout for each class for different flights
    static {

        aircraft_Template.put("B777-300ER", Map.of(
                "capacity", 354,

                "first", Map.of(
                        "seats", 8,
                        "seatsPerRow", 3,
                        "layout", List.of(1,1,1),
                        "lavatoryRows", List.of(3),
                        "galleyRows", List.of(1)
                ),

                "business", Map.of(
                        "seats", 42,
                        "seatsPerRow", 4,
                        "layout", List.of(1,2,1),
                        "lavatoryRows", List.of(11),
                        "galleyRows", List.of(1)
                ),

                "economy", Map.of(
                        "seats", 304,
                        "seatsPerRow", 10,
                        "layout", List.of(3,4,3),

                        "bassinetRows", List.of(1),
                        "exitRows", List.of(11,21),
                        "extraLegroomRows", List.of(1,11,21),
                        "nonRecliningRows", List.of(1,10,11,20,21,31),

                        "lavatoryRows", List.of(16,31),
                        "galleyRows", List.of(1,31)
                )
        ));

        aircraft_Template.put("B777-200LR", Map.of(
                "capacity", 317,

                "first", Map.of(
                        "seats", 8,
                        "seatsPerRow", 3,
                        "layout", List.of(1,1,1),
                        "lavatoryRows", List.of(3),
                        "galleyRows", List.of(1)
                ),

                "business", Map.of(
                        "seats", 42,
                        "seatsPerRow", 4,
                        "layout", List.of(1,2,1),
                        "lavatoryRows", List.of(11),
                        "galleyRows", List.of(1)
                ),

                "economy", Map.of(
                        "seats", 267,
                        "seatsPerRow", 9,
                        "layout", List.of(3,3,3),

                        "bassinetRows", List.of(1),
                        "exitRows", List.of(10,20),
                        "extraLegroomRows", List.of(1,10,20),
                        "nonRecliningRows", List.of(1,9,10,19,20,30),

                        "lavatoryRows", List.of(15,30),
                        "galleyRows", List.of(1,30)
                )
        ));

        aircraft_Template.put("B787-9", Map.of(
                "capacity", 290,

                "first", Map.of(
                        "seats", 8,
                        "seatsPerRow", 3,
                        "layout", List.of(1,1,1),
                        "lavatoryRows", List.of(3),
                        "galleyRows", List.of(1)
                ),

                "business", Map.of(
                        "seats", 30,
                        "seatsPerRow", 4,
                        "layout", List.of(1,2,1),
                        "lavatoryRows", List.of(8),
                        "galleyRows", List.of(1)
                ),

                "economy", Map.of(
                        "seats", 252,
                        "seatsPerRow", 9,
                        "layout", List.of(3,3,3),

                        "bassinetRows", List.of(1),
                        "exitRows", List.of(9,19),
                        "extraLegroomRows", List.of(1,9,19),
                        "nonRecliningRows", List.of(1,8,9,18,19,28),

                        "lavatoryRows", List.of(14,28),
                        "galleyRows", List.of(1,28)
                )
        ));

        aircraft_Template.put("B787-8", Map.of(
                "capacity", 254,

                "first", Map.of(
                        "seats", 8,
                        "seatsPerRow", 3,
                        "layout", List.of(1,1,1),
                        "lavatoryRows", List.of(3),
                        "galleyRows", List.of(1)
                ),

                "business", Map.of(
                        "seats", 20,
                        "seatsPerRow", 4,
                        "layout", List.of(1,2,1),
                        "lavatoryRows", List.of(5),
                        "galleyRows", List.of(1,5)
                ),

                "economy", Map.of(
                        "seats", 226,
                        "seatsPerRow", 9,
                        "layout", List.of(3,3,3),

                        "bassinetRows", List.of(1),
                        "exitRows", List.of(9,18),
                        "extraLegroomRows", List.of(1,9,18),
                        "nonRecliningRows", List.of(1,8,9,17,18,26),

                        "lavatoryRows", List.of(13,26),
                        "galleyRows", List.of(1,26)
                )
        ));

        aircraft_Template.put("A380", Map.of(
                "capacity", 489,

                "first", Map.of(
                        "seats", 14,
                        "seatsPerRow", 4,
                        "layout", List.of(1,2,1),
                        "lavatoryRows", List.of(4),
                        "galleyRows", List.of(1)
                ),

                "business", Map.of(
                        "seats", 76,
                        "seatsPerRow", 4,
                        "layout", List.of(1,2,1),
                        "lavatoryRows", List.of(19),
                        "galleyRows", List.of(1)
                ),

                "economy", Map.of(
                        "seats", 399,
                        "seatsPerRow", 10,
                        "layout", List.of(3,4,3),

                        "bassinetRows", List.of(1),
                        "exitRows", List.of(14,28),
                        "extraLegroomRows", List.of(1,14,28),
                        "nonRecliningRows", List.of(1,13,14,27,28,40),

                        "lavatoryRows", List.of(20,40),
                        "galleyRows", List.of(1,40)
                )
        ));

        aircraft_Template.put("A350-900", Map.of(
                "capacity", 315,

                "first", Map.of(
                        "seats", 8,
                        "seatsPerRow", 3,
                        "layout", List.of(1,1,1),
                        "lavatoryRows", List.of(3),
                        "galleyRows", List.of(1)
                ),

                "business", Map.of(
                        "seats", 38,
                        "seatsPerRow", 4,
                        "layout", List.of(1,2,1),
                        "lavatoryRows", List.of(10),
                        "galleyRows", List.of(1)
                ),

                "economy", Map.of(
                        "seats", 269,
                        "seatsPerRow", 9,
                        "layout", List.of(3,3,3),

                        "bassinetRows", List.of(1),
                        "exitRows", List.of(10,20),
                        "extraLegroomRows", List.of(1,10,20),
                        "nonRecliningRows", List.of(1,9,10,19,20,30),

                        "lavatoryRows", List.of(15,30),
                        "galleyRows", List.of(1,30)
                )
        ));

        aircraft_Template.put("A350-1000", Map.of(
                "capacity", 360,

                "first", Map.of(
                        "seats", 8,
                        "seatsPerRow", 3,
                        "layout", List.of(1,1,1),
                        "lavatoryRows", List.of(3),
                        "galleyRows", List.of(1)
                ),

                "business", Map.of(
                        "seats", 46,
                        "seatsPerRow", 4,
                        "layout", List.of(1,2,1),
                        "lavatoryRows", List.of(12),
                        "galleyRows", List.of(1)
                ),

                "economy", Map.of(
                        "seats", 306,
                        "seatsPerRow", 9,
                        "layout", List.of(3,3,3),

                        "bassinetRows", List.of(1),
                        "exitRows", List.of(11,23),
                        "extraLegroomRows", List.of(1,11,23),
                        "nonRecliningRows", List.of(1,10,11,22,23,34),

                        "lavatoryRows", List.of(17,34),
                        "galleyRows", List.of(1,34)
                )
        ));

        aircraft_Template.put("A330-300", Map.of(
                "capacity", 300,

                "first", Map.of(
                        "seats", 8,
                        "seatsPerRow", 4,
                        "layout", List.of(1,2,1),
                        "lavatoryRows", List.of(2),
                        "galleyRows", List.of(1)
                ),

                "business", Map.of(
                        "seats", 34,
                        "seatsPerRow", 6,
                        "layout", List.of(2,2,2),
                        "lavatoryRows", List.of(6),
                        "galleyRows", List.of(1)
                ),

                "economy", Map.of(
                        "seats", 258,
                        "seatsPerRow", 8,
                        "layout", List.of(2,4,2),

                        "bassinetRows", List.of(1),
                        "exitRows", List.of(11,22),
                        "extraLegroomRows", List.of(1,11,22),
                        "nonRecliningRows", List.of(1,10,11,21,22,33),

                        "lavatoryRows", List.of(17,33),
                        "galleyRows", List.of(1,33)
                )
        ));

        aircraft_Template.put("A340-600", Map.of(
                "capacity", 380,

                "first", Map.of(
                        "seats", 8,
                        "seatsPerRow", 3,
                        "layout", List.of(1,1,1),
                        "lavatoryRows", List.of(3),
                        "galleyRows", List.of(1)
                ),

                "business", Map.of(
                        "seats", 56,
                        "seatsPerRow", 6,
                        "layout", List.of(2,2,2),
                        "lavatoryRows", List.of(10),
                        "galleyRows", List.of(1)
                ),

                "economy", Map.of(
                        "seats", 316,
                        "seatsPerRow", 8,
                        "layout", List.of(2,4,2),

                        "bassinetRows", List.of(1),
                        "exitRows", List.of(14,28),
                        "extraLegroomRows", List.of(1,14,28),
                        "nonRecliningRows", List.of(1,13,14,27,28,40),

                        "lavatoryRows", List.of(20,40),
                        "galleyRows", List.of(1,40)
                )
        ));
    }

    // To get the current fleet template date (flights used by the airlines and their configurations) to frontend
    public Map<String, Object> getAircraft_Template(){
        System.out.println(aircraft_Template);

        return aircraft_Template;
    }

    // get a specific class from a specific aircraft
    public Map<String, Object> getAircraftClass(String aircraftName, String className){

        Map<String, Object> aircraft = (Map<String, Object>) aircraft_Template.get(aircraftName);
        System.out.println(aircraft);
        System.out.println(aircraft.get(className.toLowerCase()));

        return (Map<String, Object>) aircraft.get(className.toLowerCase());
    }

    public void renderSeats(FlightModel flightModel, String aircraftModel, String className){
        System.out.println(aircraftModel);
        Map<String, Object> aircraft = (Map<String, Object>) aircraft_Template.get(aircraftModel);
        Map<String, Object> aircraft_class = (Map<String, Object>) aircraft.get(className.toLowerCase());

        int seatsPerRow = (int) aircraft_class.get("seatsPerRow");
        int capacity = (int) aircraft_class.get("seats");
        int totalSeats = 0;
        char[] rows = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        int cols = (int) Math.ceil((double) capacity/seatsPerRow);

//        Set<FlightSeatModel> seats = new HashSet<>();

        for(int i=1; i<=cols; i++){

            // COLUMNS
            for(int j=0; j<seatsPerRow; j++){


                if(totalSeats >= capacity) break;

                FlightSeatModel seatModel = new FlightSeatModel();
                seatModel.setFlight(flightModel);
                seatModel.setFlightModel(aircraftModel);
                seatModel.setSeatNumber(i   + "" + rows[j]);
                seatModel.setFlightClass(className);
                seatModel.setStatus("AVAILABLE");

//                seats.add(seatModel);

                flightModel.addFlightSeatModels(seatModel);
                totalSeats++;
            }

        }

//          flightModel.setFlightSeatModelsList(seats);
//        seatRepo.saveAll(seats);
    }

    public int getFlightCapacity(String aircraftModel){
        return (int) ((Map<String, Object>) aircraft_Template.get(aircraftModel)).get("capacity");
    }
    }





