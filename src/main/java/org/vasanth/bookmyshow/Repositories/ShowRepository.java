package org.vasanth.bookmyshow.Repositories;

import lombok.Getter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.vasanth.bookmyshow.models.Show;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface ShowRepository extends JpaRepository<Show,Long> {
    Optional<Show> findByMovie_name_AndScreen_name_AndTheater_name_AndStartTime_AndEndTime(String movieName, String screenName, String theaterName, Date startTime, Date endTime);

    List<Show> findAllByMovie_name(String movieSelected);
}
