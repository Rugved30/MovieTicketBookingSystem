package com.rugved.MovieBookingApplication.DTO;

import java.time.LocalDate;

import lombok.Data;


@Data
public class MovieDTO {
	
	private long id;
	private String name;
	private String description;
	private String genre;
	private Integer duration;
	private LocalDate releaseDate;
	private String language;
}
