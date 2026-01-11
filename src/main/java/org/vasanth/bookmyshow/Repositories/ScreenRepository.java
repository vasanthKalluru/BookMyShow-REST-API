package org.vasanth.bookmyshow.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.vasanth.bookmyshow.models.Screen;

import java.util.Optional;

public interface ScreenRepository extends JpaRepository<Screen,Long> {


    Optional<Screen> findByNameAndTheater_name(String name, String theaterName);

    Optional<Screen> findByNameAndTheaterName(String screenName, String TheaterName);
}
