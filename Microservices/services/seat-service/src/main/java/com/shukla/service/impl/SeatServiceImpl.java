package com.shukla.service.impl;

import com.shukla.enums.SeatType;
import com.shukla.model.Seat;
import com.shukla.model.SeatMap;
import com.shukla.payload.request.SeatRequest;
import com.shukla.payload.response.SeatResponse;
import com.shukla.repository.SeatMapRepository;
import com.shukla.repository.SeatRepository;
import com.shukla.service.SeatService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SeatServiceImpl implements SeatService {

    private final SeatRepository seatRepository;
    private final SeatMapRepository seatMapRepository;

    @Override
    public void generateSeats(Long seatMapId) {
        Boolean exists = seatRepository.existsBySeatMapId(seatMapId);
        if(exists){
            throw new RuntimeException("Seats already created for seat map");
        }
        SeatMap seatMap = seatMapRepository.findById(seatMapId).orElseThrow
                (()-> new RuntimeException("Seat map not found"));
        int leftSeatsPerRow = seatMap.getLeftSeatsPerRow();
        int rightSeatsPerRow = seatMap.getRightSeatsPerRow();
        int rows = seatMap.getTotalRows();
        int seatsPerRow = leftSeatsPerRow+rightSeatsPerRow;
        List<Seat> seats = new ArrayList<>();
        for(int row=1;row<=rows;row++){
            for(int col=0; col< seatsPerRow; col++){
                String seatNum = row+getSeatLetter(col);
                SeatType type = getSeatType
                        (col, leftSeatsPerRow, rightSeatsPerRow);
//                Seat seat = seats.add()
            }
        }
    }

    private SeatType getSeatType(int col, int leftSeatsPerRow, int rightSeatsPerRow) {
    return null;}

    private String getSeatLetter(int col){
        return "";
    }

    @Override
    public List<SeatResponse> getAll() {
        return List.of();
    }

    @Override
    public SeatResponse updateSeats(Long seatId, SeatRequest request) {
        return null;
    }
}
