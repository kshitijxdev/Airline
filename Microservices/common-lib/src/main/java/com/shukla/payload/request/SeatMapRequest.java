package com.shukla.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SeatMapRequest {

    @NotBlank(message = "Seat map name is required")
    private String name;

    @Positive
    @NotNull(message = "Total row is required")
    private Integer totalRows;

    @Positive
    @NotNull(message = "Right seats per row is required")
    private Integer leftSeatsPerRow;

    @Positive
    @NotNull(message = "Righ seats per row is required")
    private Integer rightSeatsPerRow;

    private Long cabinClassId;

    public String ga() {
        return null;
    }
}
