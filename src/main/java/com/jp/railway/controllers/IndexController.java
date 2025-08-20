package com.jp.railway.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class IndexController {

	@GetMapping("/saludo")
	public ResponseEntity<String> getMeeting(){
		String saludo = "Hola desde Microservicio con RailWay";
		return ResponseEntity.ok(saludo); 
	}
}
