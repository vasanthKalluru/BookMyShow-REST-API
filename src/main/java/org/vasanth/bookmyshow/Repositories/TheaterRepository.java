package org.vasanth.bookmyshow.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.vasanth.bookmyshow.models.Region;
import org.vasanth.bookmyshow.models.Theater;

import java.util.List;
import java.util.Optional;

@Repository
public interface TheaterRepository extends JpaRepository<Theater,Long> {
    List<Theater> region(Region region);

    Optional<Theater> findByNameAndRegion_Name(String name, String regionName);

    Optional<Theater> findByName(String theaterName);

}
