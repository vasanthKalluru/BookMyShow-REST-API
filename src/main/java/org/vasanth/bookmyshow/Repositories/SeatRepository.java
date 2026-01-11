package org.vasanth.bookmyshow.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.vasanth.bookmyshow.models.Seat;

@Repository
public interface SeatRepository extends JpaRepository<Seat,Long> {
}
