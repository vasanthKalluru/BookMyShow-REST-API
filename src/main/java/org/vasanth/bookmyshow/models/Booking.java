package org.vasanth.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Booking extends BaseModel{
    @ManyToMany
    private List<ShowSeat> showSeatList;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private double totalAmount;

    @OneToMany(mappedBy = "booking")
    private List<Payment> payments;

    @Enumerated(EnumType.STRING)
    private BookingStatus bookingStatus;
}
