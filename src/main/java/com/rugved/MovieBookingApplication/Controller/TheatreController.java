package com.rugved.MovieBookingApplication.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rugved.MovieBookingApplication.DTO.TheatreDTO;
import com.rugved.MovieBookingApplication.Entity.Theatre;
import com.rugved.MovieBookingApplication.Service.TheatreService;

@RestController
@RequestMapping("/api/theatre")
public class TheatreController {
	
	@Autowired
	private TheatreService theatreService;
	
	@PostMapping("/addtheatre")
	@PreAuthorize("hasRole('ADMIN')")
	private ResponseEntity<Theatre> addTheatre(@RequestBody TheatreDTO theatreDTO){
		
		return ResponseEntity.ok(theatreService.addTheatre(theatreDTO));
	}
	
	@GetMapping("/gettheatrebylocation")
	public ResponseEntity<List<Theatre>> getTheatreByLocation(@RequestParam String location){
		
		return ResponseEntity.ok(theatreService.getTheatreByLocation(location));
	}
	
	@PostMapping("/updatetheatre/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Theatre> updateTheatre(@PathVariable Long id, @RequestBody TheatreDTO theatreDTO){
		
		return ResponseEntity.ok(theatreService.updateTheatre(id, theatreDTO));
	}
	
	@DeleteMapping("/deletetheatre/{id}")
	public ResponseEntity<Void> deleteTheatre(@PathVariable Long id){
		theatreService.deleteTheatre(id);
		
		return ResponseEntity.ok().build();
	}
}
