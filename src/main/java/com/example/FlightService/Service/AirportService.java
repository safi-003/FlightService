package com.example.FlightService.Service;

import com.example.FlightService.DTO.AirportDTO;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Service
public class AirportService {

    private final List<AirportDTO> Airports = new ArrayList<>();

    @PostConstruct
    public void LoadAirportData() throws IOException {

        // First reading as BYTES
        InputStream is = getClass().getClassLoader().getResourceAsStream("airports.csv");

        if(is == null) throw new RuntimeException("Airports file not found");

        System.out.println("Airport file loaded");

        // Now convert BYTES to CHARS

        try(BufferedReader reader = new BufferedReader(new InputStreamReader(is))){

            boolean firstLine = true;
            String line = "";


            while ((line = reader.readLine()) != null){

                // If first line then skip
                if(firstLine){
                    firstLine = false;
                    continue;
                }

                System.out.println(line);

                String[] cols = line.split(",");

                int id = Integer.parseInt(cols[0].trim());
                String name = cols[1].trim();
                String city = cols[2].trim();
                String country = cols[3].trim();
                String iata = cols[4].trim();

                Airports.add(new AirportDTO(id, name, city, country, iata));
            }
        }

        System.out.println(Airports.size());

    }

    public ResponseEntity<List<AirportDTO>> search(String query){

        System.out.println(query);

        List<AirportDTO> results = Airports.stream()
                                    .filter(a -> (a.getAirportName().toLowerCase().contains(query.toLowerCase()) ||
                                    a.getCountry().toLowerCase().contains(query.toLowerCase()) ||
                                    a.getCity().toLowerCase().contains(query.toLowerCase()) ||
                                    a.getIata().toLowerCase().contains(query.toLowerCase())

                                    )).limit(4)
                                    .toList();

        System.out.println(results);

        return ResponseEntity.status(HttpStatus.OK).body(results);
    }
}
