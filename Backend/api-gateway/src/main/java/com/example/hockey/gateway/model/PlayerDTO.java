package com.example.hockey.gateway.model;

public record PlayerDTO(
	    String id,
	    String firstName,
	    String lastName,
	    String position,
	    int jerseyNumber,
	    int age,
	    String teamId,
	    String teamName
	) {}