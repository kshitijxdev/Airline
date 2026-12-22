package com.shukla.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AncillaryMetadata {

    private BaggageMetadata baggage;

    private String protectionSummary;

    private String specialServiceDetails;

    private String upgradeDetails;

}
