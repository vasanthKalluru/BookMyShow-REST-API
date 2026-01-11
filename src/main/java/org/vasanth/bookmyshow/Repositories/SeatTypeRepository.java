package org.vasanth.bookmyshow.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.vasanth.bookmyshow.models.SeatType;

import java.util.Optional;

@Repository
public interface SeatTypeRepository extends JpaRepository<SeatType,Long> {

    Optional<SeatType> findByName(String seatType);
}
