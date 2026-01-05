package com.example.FlightService.DTO;

public class AirportDTO {

    int airportId;

    String airportName;

    String city;

    String country;

    String iata;

    public int getAirportId() {
        return airportId;
    }

    public String getAirportName() {
        return airportName;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }

    public String getIata() {
        return iata;
    }

    public AirportDTO(int airportId, String airportName, String city, String country, String iata) {
        this.airportId = airportId;
        this.airportName = airportName;
        this.city = city;
        this.country = country;
        this.iata = iata;
    }
}
