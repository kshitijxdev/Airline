package com.shukla.mapper;

import com.shukla.embeddable.*;
import com.shukla.model.Fare;
import com.shukla.payload.request.FareRequest;
import com.shukla.payload.response.FareResponse;

public class FareMapper {

    public static Fare toEntity(FareRequest request){
        if(request==null)return null;

        Double calculatedPrice = request.getCurrentPrice();
        if(calculatedPrice==null){
            calculatedPrice=request.getBaseFare()+
                    request.getTaxesAndFees()+
                    request.getAirlineFees();
        }

        SeatBenefits seatBenefits = SeatBenefits.builder()
                .extraSeatSpace(bool(request.getExtraSeatSpace()))
                .preferredSeatChoice(bool
                        (request.getPreferredSeatChoice()))
                .advanceSeatSelection(bool
                        (request.getAdvanceSeatSelection()))
                .guaranteedSeatTogether(bool
                        (request.getGuaranteedSeatTogether()))
                .build();

        BoardingBenefits boardingBenefits = BoardingBenefits.builder()
                .priorityBoarding(bool(request.getPriorityBoarding()))
                .priorityCheckin(bool(request.getPriorityCheckin()))
                .fastTrackSecurity(bool(request.getFastTrackSecurity()))
                .build();

        InFlightBenefits inFlightBenefits = InFlightBenefits.builder()
                .complimentaryBeverages(bool(request.getComplimentaryBeverages()))
                .premiumMealChoice(bool(request.getPremiumMealChoice()))
                .inFlightEntertainment(bool(request.getInFlightEntertainment()))
                .complimentaryMeals(bool(request.getComplimentaryMeals()))
                .build();

        FlexibilityBenefits flexibilityBenefits = FlexibilityBenefits
                .builder()
                .freeDateChange(bool(request.getFreeDateChange()))
                .partialRefund(bool(request.getPartialRefund()))
                .fullRefund(bool(request.getFullRefund()))
                .build();

        PremiumServiceBenefits premiumServiceBenefit = PremiumServiceBenefits
                .builder()
                .loungeAccess(bool(request.getLoungeAccess()))
                .airportTransfer(bool(request.getAirportTransfer()))
                .build();

        return Fare.builder()
                .name(request.getName())
                .rbdCode(request.getRbdCode())
                .flightId(request.getFlightId())
                .cabinClassId(request.getFlightId())
                .baseFare(request.getBaseFare())
                .taxesAndFees(request.getTaxesAndFees())
                .airlineFees(request.getAirlineFees())
                .currentPrice(calculatedPrice)
                .fareLabel(request.getFareLabel())
                .seatBenefits(seatBenefits)
                .boardingBenefits(boardingBenefits)
                .inFlightBenefits(inFlightBenefits)
                .flexibilityBenefits(flexibilityBenefits)
                .premiumServiceBenefits(premiumServiceBenefit)
                .build();

    }

    public static FareResponse toResponse(Fare fare){
        if(fare==null)return null;

        return FareResponse.builder()
                .id(fare.getId())
                .name(fare.getName())
                .rbdCode(fare.getRbdCode())
                .flightId(fare.getFlightId())
                .cabinClassId(fare.getCabinClassId())
                .cabinClass(fare.getCabinClass())
                .baseFare(fare.getBaseFare())
                .taxesAndFees(fare.getTaxesAndFees())
                .airlineFees(fare.getAirlineFees())
                .currentPrice(fare.getCurrentPrice())
                .totalPrice(fare.getTotalPrice())
                .fareLabel(fare.getFareLabel())
                //.fareRulesId()
                .extraSeatSpace(fare.getSeatBenefits()!=null? fare
                        .getSeatBenefits().getExtraSeatSpace():false)
                .preferredSeatChoice(fare.getSeatBenefits()!=null?fare
                        .getSeatBenefits().getPreferredSeatChoice():false)
                .advanceSeatSelection(fare.getSeatBenefits()!=null? fare.
                        getSeatBenefits().getAdvanceSeatSelection():false)
                .guaranteedSeatTogether(fare.getSeatBenefits()!=null?fare.
                        getSeatBenefits().getGuaranteedSeatTogether():false)
                .priorityBoarding(fare.getBoardingBenefits()!=null?fare
                        .getBoardingBenefits().getPriorityBoarding():false)
                .priorityCheckIn(fare.getBoardingBenefits()!=null? fare
                        .getBoardingBenefits().getPriorityCheckin():false)
                .fastTrackSecurity(fare.getBoardingBenefits()!=null? fare
                        .getBoardingBenefits().getFastTrackSecurity():false)
                .complimentaryBeverages(fare.getInFlightBenefits()!=null?
                        fare.getInFlightBenefits()
                                .getComplimentaryBeverages():false)
                .premiumMealChoice(fare.getInFlightBenefits()!=null? fare.
                        getInFlightBenefits().getPremiumMealChoice():false)
                .inFlightEntertainment(fare.getInFlightBenefits()!=null?
                        fare.getInFlightBenefits()
                                .getInFlightEntertainment():false)
                .inFlightInternet(fare.getInFlightBenefits()!=null?
                        fare.getInFlightBenefits()
                                .getInFlightInternet() :false)
                .complimentaryMeals(fare.getInFlightBenefits()!=null?
                        fare.getInFlightBenefits().getComplimentaryMeals()
                        :false)
                .freeDateChange(fare.getFlexibilityBenefits()!=null?
                        fare.getFlexibilityBenefits()
                                .getFreeDateChange():false)
                .partialRefund(fare.getFlexibilityBenefits()!=null?
                        fare.getFlexibilityBenefits()
                                .getPartialRefund():false)
                .fullRefund(fare.getFlexibilityBenefits()!=null? fare
                        .getFlexibilityBenefits().getFullRefund():false)
                .loungeAccess(fare.getPremiumServiceBenefits()!=null? fare
                        .getPremiumServiceBenefits().getLoungeAccess():false)
                .airportTransfer(fare.getPremiumServiceBenefits()!=null?
                        fare.getPremiumServiceBenefits()
                                .getAirportTransfer():false)
                //.fareRules()
                //.baggagePolicy()
                .createdAt(fare.getCreatedAt())
                .updatedAt(fare.getUpdatedAt())
                .build();
    }

    public static void updateEntity(FareRequest request,
                                            Fare existing){
        if (request == null || existing == null) return;

        if (request.getName() != null) existing.setName(request.getName());
        if (request.getRbdCode() != null)
            existing.setRbdCode(request.getRbdCode());
        if (request.getFlightId() != null)
            existing.setFlightId(request.getFlightId());
        if (request.getCabinClassId() != null)
            existing.setCabinClassId(request.getCabinClassId());

        if (request.getBaseFare() != null)
            existing.setBaseFare(request.getBaseFare());
        if (request.getTaxesAndFees() != null)
            existing.setTaxesAndFees(request.getTaxesAndFees());
        if (request.getAirlineFees() != null)
            existing.setAirlineFees(request.getAirlineFees());
        if (request.getCurrentPrice() != null)
            existing.setCurrentPrice(request.getCurrentPrice());
        if (request.getFareLabel() != null)
            existing.setFareLabel(request.getFareLabel());

        SeatBenefits sb = existing.getSeatBenefits();
        if (request.getExtraSeatSpace() != null) sb
                .setExtraSeatSpace(request.getExtraSeatSpace());
        if (request.getPreferredSeatChoice() != null) sb
                .setPreferredSeatChoice(request.getPreferredSeatChoice());
        if (request.getAdvanceSeatSelection() != null)
            sb.setAdvanceSeatSelection(request.getAdvanceSeatSelection());
        if (request.getGuaranteedSeatTogether() != null)
            sb.setGuaranteedSeatTogether
                    (request.getGuaranteedSeatTogether());

        BoardingBenefits bb = existing.getBoardingBenefits();
        if (request.getPriorityBoarding() != null) bb
                .setPriorityBoarding(request.getPriorityBoarding());
        if (request.getPriorityCheckin() != null) bb
                .setPriorityCheckin(request.getPriorityCheckin());
        if (request.getFastTrackSecurity() != null) bb
                .setFastTrackSecurity(request.getFastTrackSecurity());

        InFlightBenefits ifb = existing.getInFlightBenefits();
        if (request.getComplimentaryMeals() != null) ifb
                .setComplimentaryMeals(request.getComplimentaryMeals());
        if (request.getPremiumMealChoice() != null) ifb
                .setPremiumMealChoice(request.getPremiumMealChoice());
        if (request.getInFlightInternet() != null) ifb
                .setInFlightInternet(request.getInFlightInternet());
        if (request.getInFlightEntertainment() != null) ifb
                .setInFlightEntertainment
                        (request.getInFlightEntertainment());
        if (request.getComplimentaryBeverages() != null) ifb
                .setComplimentaryBeverages
                        (request.getComplimentaryBeverages());

        FlexibilityBenefits fb = existing.getFlexibilityBenefits();
        if (request.getFreeDateChange() != null) fb.setFreeDateChange(request.getFreeDateChange());
        if (request.getPartialRefund() != null) fb.setPartialRefund(request.getPartialRefund());
        if (request.getFullRefund() != null) fb.setFullRefund(request.getFullRefund());

        PremiumServiceBenefits psb = existing.getPremiumServiceBenefits();
        if (request.getLoungeAccess() != null)
            psb.setLoungeAccess(request.getLoungeAccess());
        if (request.getAirportTransfer() != null)
            psb.setAirportTransfer(request.getAirportTransfer());
    }

    private static boolean bool(Boolean value){
        return value!=null?value:false;
    }
}
