package com.example.hockey.discovery.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;

@Document(collection = "teams")
public class Team {

    @Id
    private String id;

    @NotBlank
    private String name;

    @NotBlank
    private String city;

    @Min(1800)
    private int founded;

    @NotBlank
    private String coachName;

    // --- Getters and Setters ---
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }

    public int getFounded() {
        return founded;
    }
    public void setFounded(int founded) {
        this.founded = founded;
    }

    public String getCoachName() {
        return coachName;
    }
    public void setCoachName(String coachName) {
        this.coachName = coachName;
    }
}
