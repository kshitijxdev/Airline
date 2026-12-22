package com.shukla.service;

import com.shukla.payload.request.SeatRequest;
import com.shukla.payload.response.SeatResponse;
import java.util.List;

public interface SeatService {
    void generateSeats(Long seatMapId);
    List<SeatResponse> getAll();
    SeatResponse updateSeats(Long seatId, SeatRequest request);

}
