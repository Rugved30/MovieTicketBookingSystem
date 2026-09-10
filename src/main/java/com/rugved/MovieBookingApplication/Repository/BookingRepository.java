package com.rugved.MovieBookingApplication.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rugved.MovieBookingApplication.Entity.Booking;
import com.rugved.MovieBookingApplication.Entity.BookingStatus;

public interface BookingRepository extends JpaRepository<Booking, Long> {
	List<Booking> findByUserId(Long userId);
	List<Booking> findByShowId(Long showId);
	List<Booking> findByBookingStatus(BookingStatus bookingStatus);
}
