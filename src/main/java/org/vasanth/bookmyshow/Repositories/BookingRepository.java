package org.vasanth.bookmyshow.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.vasanth.bookmyshow.models.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Long> {
}
