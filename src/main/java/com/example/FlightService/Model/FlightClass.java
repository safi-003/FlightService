package com.example.FlightService.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Entity
public class FlightClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int classId;

    String className;

    int seatCount;

    String priceMultiplier;

    int vacant;

    @ManyToOne
    @JoinColumn(name="flight_id")
    @JsonBackReference
    FlightModel flight;

    @OneToMany(mappedBy = "flightClass", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    @OrderBy("tierRank ASC")
    Set<FlightTier> tiers = new LinkedHashSet<>();

    public void addTier(FlightTier tier){
        tiers.add(tier);
        tier.setFlightClass(this);
    }

    public FlightClass(){}

    public FlightClass(FlightClass fc) {
        this.classId = fc.classId;
        this.className = fc.className;
        this.seatCount = fc.seatCount;
        this.priceMultiplier = fc.priceMultiplier;
        this.flight = fc.flight;
        this.vacant = fc.vacant;
    }

    public Set<FlightTier> getTiers() {
        return tiers;
    }

    public int getVacant() {
        return vacant;
    }

    public void setVacant(int vacant) {
        this.vacant = vacant;
    }

    public void setTiers(Set<FlightTier> tiers) {
        this.tiers = tiers;
    }

    public FlightModel getFlight() {
        return flight;
    }

    public void setFlight(FlightModel flight) {
        this.flight = flight;
    }

    public String getPriceMultiplier() {
        return priceMultiplier;
    }

    public void setPriceMultiplier(String priceMultiplier) {
        this.priceMultiplier = priceMultiplier;
    }

    public int getSeatCount() {
        return seatCount;
    }

    public void setSeatCount(int seatCount) {
        this.seatCount = seatCount;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public int getClassId() {
        return classId;
    }

    public void setClassId(int classId) {
        this.classId = classId;
    }
}
