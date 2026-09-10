package com.rugved.MovieBookingApplication.Repository;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;
import com.rugved.MovieBookingApplication.Entity.Show;

public interface ShowRepository extends JpaRepository<Show, Long> {
	Optional<List<Show>> findByMovieId(Long movieId);
	Optional<List<Show>> findByTheatreId(Long theatreId);
}
