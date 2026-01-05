package com.example.FlightService.DTO;
import com.example.FlightService.Model.FlightClass;
import com.example.FlightService.Model.FlightModel;
import com.example.FlightService.Model.FlightTier;

import java.util.List;

public class CreateFlightDTO {


    private FlightModel flightModel;

    List<FlightClass> flightClassList;

    List<FlightTier> flightTierList;

    public CreateFlightDTO(FlightModel flightModel, List<FlightClass> flightClassList, List<FlightTier> flightTierList) {
        this.flightModel = flightModel;
        this.flightClassList = flightClassList;
        this.flightTierList = flightTierList;
    }

    public FlightModel getFlightModel() {
        return flightModel;
    }

    public void setFlightModel(FlightModel flightModel) {
        this.flightModel = flightModel;
    }

    public List<FlightClass> getFlightClassList() {
        return flightClassList;
    }

    public void setFlightClassList(List<FlightClass> flightClassList) {
        this.flightClassList = flightClassList;
    }

    public List<FlightTier> getFlightTierList() {
        return flightTierList;
    }

    public void setFlightTierList(List<FlightTier> flightTierList) {
        this.flightTierList = flightTierList;
    }
}
