package org.vasanth.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Payment extends BaseModel{
    private String transactionId;

    @Enumerated(EnumType.STRING)
    private PaymentProvider paymentProvider;

    private double amount;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;
}
