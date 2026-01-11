package org.vasanth.bookmyshow.DTOs;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class ReserveBookingRequestDto {
    private Long userId;
    private Long showId;
    private List<Long> selectedSeatIds;
}
