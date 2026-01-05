package com.example.FlightService.Templates;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class SeatPricingTemplate {

    public static final Map<String, Integer> SeatTypeModifier = Map.of(
            "STANDARD", 200,
            "EXTRA_LEGROOM", 1200,
            "BASSINET", 800,
            "EXIT_ROW", 2000,
            "NON_RECLINING", -200
    );

    public static final Map<String, Integer> ZoneModifier = Map.of(
            "FORWARD_ZONE", 300,
            "MIDDLE_ZONE", 0,
            "REAR_ZONE", -150
    );


    public Map<String, Map<String, Integer>> getAllModifiers() {
        return Map.of("SeatTypeModifier", SeatTypeModifier,
                "ZoneModifier", ZoneModifier);
    }
}
