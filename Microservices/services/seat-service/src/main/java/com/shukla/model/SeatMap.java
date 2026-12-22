package com.shukla.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class SeatMap {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String name;

    private Integer totalRows;

    @Column(nullable = false)
    private Integer rightSeatsPerRow;

    private Integer leftSeatsPerRow;

    @Column(nullable = false)
    private Long airlineId;

//    @OneToMany
//    private List<Seat> seats;

    @OneToOne
    private CabinClass cabinClass;

}
