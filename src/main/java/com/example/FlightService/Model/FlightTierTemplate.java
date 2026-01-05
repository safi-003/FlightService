package com.example.FlightService.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.*;

public class FlightTierTemplate {

    private List<Object> seatSelection;
    private List<Object> baggage;
    private List<Object> changePolicy;
    private List<Object> refundPolicy;
    private List<Object> priorityAccess;
    private List<Object> upgradeEligibility;
    private List<Object> chauffeurDrive;
    private List<Object> loungeAccess;

    public FlightTierTemplate(List<Object> seatSelection,
                              List<Object> baggage,
                              List<Object> changePolicy,
                              List<Object> refundPolicy,
                              List<Object> priorityAccess,
                              List<Object> upgradeEligibility,
                              List<Object> chauffeurDrive,
                              List<Object> loungeAccess) {

        this.seatSelection = seatSelection;
        this.baggage = baggage;
        this.changePolicy = changePolicy;
        this.refundPolicy = refundPolicy;
        this.priorityAccess = priorityAccess;
        this.upgradeEligibility = upgradeEligibility;
        this.chauffeurDrive = chauffeurDrive;
        this.loungeAccess = loungeAccess;
    }


    public List<Object> getSeatSelection() {
        return seatSelection;
    }

    public void setSeatSelection(List<Object> seatSelection) {
        this.seatSelection = seatSelection;
    }

    public void setBaggage(List<Object> baggage) {
        this.baggage = baggage;
    }

    public List<Object> getChangePolicy() {
        return changePolicy;
    }

    public void setChangePolicy(List<Object> changePolicy) {
        this.changePolicy = changePolicy;
    }

    public List<Object> getRefundPolicy() {
        return refundPolicy;
    }

    public void setRefundPolicy(List<Object> refundPolicy) {
        this.refundPolicy = refundPolicy;
    }

    public List<Object> getPriorityAccess() {
        return priorityAccess;
    }

    public void setPriorityAccess(List<Object> priorityAccess) {
        this.priorityAccess = priorityAccess;
    }

    public List<Object> getUpgradeEligibility() {
        return upgradeEligibility;
    }

    public void setUpgradeEligibility(List<Object> upgradeEligibility) {
        this.upgradeEligibility = upgradeEligibility;
    }

    public List<Object> getChauffeurDrive() {
        return chauffeurDrive;
    }

    public void setChauffeurDrive(List<Object> chauffeurDrive) {
        this.chauffeurDrive = chauffeurDrive;
    }

    public List<Object> getLoungeAccess() {
        return loungeAccess;
    }

    public void setLoungeAccess(List<Object> loungeAccess) {
        this.loungeAccess = loungeAccess;
    }

    public static Map<String, Map<String, FlightTierTemplate>> getAllTemplate() {
        return Templates;
    }

    public static Map<String, FlightTierTemplate> classTiers(String className){
        if(className == null){
            System.out.println("Empty classname" + className);
            return Collections.emptyMap();
        }

        return Templates.get(className);
    }

    public static Map<String, Object> getBaggage(){
        return baggageRules;
    }

    public static final Map<String, Map<String, FlightTierTemplate>> Templates = new LinkedHashMap<>();

    public static final Map<String, Object> baggageRules;

    // Tier's Baggage Details
    static {

      baggageRules = Map.of("cabinBaggage", "7",
            "checkedBaggage", Map.of(
                    "economy", Map.of(
                            "basic", 0,
                            "value", 25,
                            "comfort", 30,
                            "deluxe", 40
                    ),
                    "business", Map.of(
                            "comfort", 40,
                            "deluxe", 50
                    ),
                    "first", Map.of(
                            "comfort", 40,
                            "deluxe", 50
                    )

            ),

                    "extraBaggage", Map.of(
                    "perSlab", 5,
                    "pricePerSlab", 3900,
                    "maxExtraBaggage", 50,
                    "maxCapacityPerBag", 32
            ));
    }

    // Tier Template
    static{

        Map<String, FlightTierTemplate> economy = new LinkedHashMap<>();

        economy.put( "BASIC", new FlightTierTemplate(

                List.of(false, "Free Seat Selection"),
                List.of(true, "1×7Kg Cabin Baggage Only"),
                List.of(false, "Change not permitted"),
                List.of(false, "Refund not permitted"),
                List.of(false, "No Priority Access"),
                List.of(false, "Not Eligible to Upgrade"),
                List.of(false, "No Chauffeur Drive"),
                List.of(false, "No Lounge Access")
        ));

        economy.put("VALUE", new FlightTierTemplate(

                List.of(true, "Free Seat Selection"),
                List.of(true, "25kg checked baggage"),
                List.of(true, "Change permitted with fee"),
                List.of(false, "Refund not permitted"),
                List.of(false, "No Priority Access"),
                List.of(true, "Eligible to Upgrade"),
                List.of(false, "No Chauffeur Drive"),
                List.of(false, "No Lounge Access")
        ));

        economy.put("COMFORT", new FlightTierTemplate(

                List.of(true, "Free Standard Seats"),
                List.of(true, "30kg checked baggage"),
                List.of(true, "Change permitted with fee"),
                List.of(true, "Refund permitted with fee"),
                List.of(false, "No Priority Access"),
                List.of(true, "Eligible to Upgrade"),
                List.of(true, "Chauffeur Drive"),
                List.of(true, "Lounge Access")
        ));

        economy.put("DELUXE", new FlightTierTemplate(

                        List.of(true, "Free Extra Legroom Seats"),
                        List.of(true, "40kg checked baggage"),
                        List.of(true, "Change for free"),
                        List.of(true, "Refund for free"),
                        List.of(true, "Priority Access"),
                        List.of(true, "Eligible to Upgrade"),
                        List.of(true, "Chauffeur Drive"),
                        List.of(true, "Lounge Access")
        ));

        Map<String, FlightTierTemplate> business = new LinkedHashMap<>();

        business.put("COMFORT", new FlightTierTemplate(

                List.of(true, "Free Seat Selection"),
                List.of(true, "40kg checked baggage"),
                List.of(true, "Change permitted with fee"),
                List.of(true, "Refund permitted with fee"),
                List.of(true, "Priority Access"),
                List.of(true, "Eligible to Upgrade"),
                List.of(true, "Chauffeur Drive"),
                List.of(true, "Lounge Access")
        ));

        business.put("DELUXE", new FlightTierTemplate(

                List.of(true, "Free Extra Legroom Seats"),
                List.of(true, "50kg checked baggage"),
                List.of(true, "Change for free"),
                List.of(true, "Refund for free"),
                List.of(true, "Priority Access"),
                List.of(true, "Eligible to Upgrade"),
                List.of(true, "Chauffeur Drive"),
                List.of(true, "Lounge Access")
        ));

        Map<String, FlightTierTemplate> first = new LinkedHashMap<>();

        first.put("COMFORT", new FlightTierTemplate(

                List.of(true, "Free Seat Selection"),
                List.of(true, "40kg checked baggage"),
                List.of(true, "Change permitted with fee"),
                List.of(true, "Refund permitted with fee"),
                List.of(true, "Priority Access"),
                List.of(true, "Eligible to Upgrade"),
                List.of(true, "Chauffeur Drive"),
                List.of(true, "Lounge Access")
        ));

        first.put("DELUXE", new FlightTierTemplate(

                        List.of(true, "Free Extra Legroom Seats"),
                        List.of(true, "50kg checked baggage"),
                        List.of(true, "Change for free"),
                        List.of(true, "Refund for free"),
                        List.of(true, "Priority Access"),
                        List.of(true, "Eligible to Upgrade"),
                        List.of(true, "Chauffeur Drive"),
                        List.of(true, "Lounge Access")
        ));

        Templates.put("ECONOMY", economy);
        Templates.put("BUSINESS", business);
        Templates.put("FIRST", first);
    }

}
