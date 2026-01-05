package com.example.FlightService.DTO;

import java.time.LocalDate;

public class FlightDTO {

    String dep;
    String arr;
    LocalDate depTime;
    LocalDate arrTime;
    int basePrice;

    public int getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(int basePrice) {
        this.basePrice = basePrice;
    }

    public String getDep() {
        return dep;
    }

    public void setDep(String dep) {
        this.dep = dep;
    }

    public String getArr() {
        return arr;
    }

    public void setArr(String arr) {
        this.arr = arr;
    }

    public LocalDate getDepTime() {
        return depTime;
    }

    public void setDepTime(LocalDate depTime) {
        this.depTime = depTime;
    }

    public LocalDate getArrTime() {
        return arrTime;
    }

    public void setArrTime(LocalDate arrTime) {
        this.arrTime = arrTime;
    }
}
