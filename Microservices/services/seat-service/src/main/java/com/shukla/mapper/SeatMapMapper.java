package com.shukla.mapper;

import com.shukla.model.CabinClass;
import com.shukla.model.SeatMap;
import com.shukla.payload.request.SeatMapRequest;
import com.shukla.payload.response.SeatMapResponse;

public class SeatMapMapper {

    public static SeatMap toEntity(SeatMapRequest request,
                                   CabinClass cabinClass){
        return SeatMap.builder()
                .name(request.getName())
                .totalRows(request.getTotalRows())
                .leftSeatsPerRow(request.getLeftSeatsPerRow())
                .rightSeatsPerRow(request.getRightSeatsPerRow())
                .cabinClass(cabinClass)
                .build();
    }

    public static void updateEntity(SeatMapRequest request,
                                             SeatMap seatMap){
        seatMap.setName(request.getName());
        seatMap.setTotalRows(request.getTotalRows());
        seatMap.setLeftSeatsPerRow(request.getLeftSeatsPerRow());
        seatMap.setRightSeatsPerRow(request.getRightSeatsPerRow());
    }

    public static SeatMapResponse toResponse(SeatMap seatMap){
        if(seatMap==null)return null;

        return SeatMapResponse.builder()
                .id(seatMap.getId())
                .name(seatMap.getName())
                .totalRows(seatMap.getTotalRows())
                .leftSeatsPerRow(seatMap.getLeftSeatsPerRow())
                .rightSeatPerRow(seatMap.getRightSeatsPerRow())
                .airlineId(seatMap.getAirlineId())
                .cabinClassId(seatMap.getCabinClass()!=null?
                        seatMap.getCabinClass().getId():null)
                .cabinClassName(seatMap.getCabinClass()!=null?
                        seatMap.getCabinClass().getName().toString():null)
                .cabinClassCode(seatMap.getCabinClass()!=null?
                        seatMap.getCabinClass().getCode():null)
                .build();

    }


}
