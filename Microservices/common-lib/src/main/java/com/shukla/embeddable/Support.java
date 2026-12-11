package com.shukla.embeddable;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Support {

    private String email;
    private String phone;
    private String hours;
}
