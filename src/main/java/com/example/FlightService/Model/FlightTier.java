package com.example.FlightService.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class FlightTier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Enumerated(EnumType.STRING)
    private EnumTierName tierName;
    private String price;
    private String className;

    @JsonIgnore
    private int tierRank;

    @ManyToOne
    @JoinColumn(name= "classId")
    @JsonBackReference
    private FlightClass flightClass;

    public FlightTier(){}

    public FlightTier(FlightTier ft) {
        this.id = ft.id;
        this.tierName = ft.tierName;
        this.price = ft.price;
        this.className = ft.className;
        this.flightClass = ft.flightClass;
    }

    public int getTierRank() {
        return tierRank;
    }

    public void setTierRank(int tierRank) {
        this.tierRank = tierRank;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public EnumTierName getTierName() {
        return tierName;
    }

    public void setTierName(EnumTierName tierName) {
        this.tierName = tierName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public FlightClass getFlightClass() {
        return flightClass;
    }

    public void setFlightClass(FlightClass flightClass) {
        this.flightClass = flightClass;
    }
}
