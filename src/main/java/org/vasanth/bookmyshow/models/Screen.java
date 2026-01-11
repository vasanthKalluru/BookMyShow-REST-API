package org.vasanth.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Screen extends BaseModel{
    private String name;

    @ManyToOne
    private Theater theater;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    private List<ScreenFeatures> featuresList;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "screen_id")
    private List<Seat> seats;
}
