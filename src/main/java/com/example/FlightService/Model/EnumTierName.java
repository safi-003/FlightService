package com.example.FlightService.Model;

public enum EnumTierName {

    BASIC(1),
    VALUE(2),
    COMFORT(3),
    DELUXE(4);

    private final int rank;

    EnumTierName(int rank){
        this.rank = rank;
    }

    public int getRank(){
        return rank;
    }
}
