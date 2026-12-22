package com.shukla.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BaggageMetadata {

    private Integer weight;
    private String unit;
    private Integer pieces;
    private String category;
    private String dimensions;
    private String notes;
}
