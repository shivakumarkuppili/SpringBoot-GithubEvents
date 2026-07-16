package com.hackerrank.gevents.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.hackerrank.gevents.model.Event;
import com.hackerrank.gevents.repository.EventRepository;

@RestController
public class EventController {
	@Autowired
	EventRepository er;
	
	@PostMapping("/events")
	public ResponseEntity<Event> create(@RequestBody Event event){
		return new ResponseEntity<Event>( er.save(event),HttpStatusCode.valueOf(201)); 
		
	} 
	
	@GetMapping("/events")
	public ResponseEntity<List<Event>> getall(){
		return new ResponseEntity<List<Event>>(er.findAll(),HttpStatusCode.valueOf(200)); 
	}
	
	@GetMapping("/events/{id}")
	public ResponseEntity<Event> getById(@PathVariable Integer id ){
		Event e=er.findById(id).orElse(null);
		if(e==null) { 
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok().body(e);
	}
	
	@GetMapping("/repos/{repoId}/events")
	public ResponseEntity<List<Event>> getbyrepoid(@PathVariable Integer repoId)
	{
		List<Event> e1=er.findByRepoId(repoId);
		if(e1.isEmpty()) { 
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok().body(e1); 
		
		
	}

}
