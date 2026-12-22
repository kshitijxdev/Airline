package com.shukla.embeddable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PremiumServiceBenefits {

    @Column(name = "lounge_access",nullable = false)
    @Builder.Default
    private Boolean loungeAccess =false;

    @Column(name = "airport_transfer",nullable = false)
    @Builder.Default
    private Boolean airportTransfer=false;
}
