package com.example.hockey.schedule.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "matches")
public class Match {
    @Id
    private String id;

    @NotBlank
    private String homeTeam;

    @NotBlank
    private String awayTeam;

    @NotNull
    private LocalDateTime matchDate;

    @NotBlank
    private String location;

    // Scores are optional at creation; default to 0
    private Integer homeScore;
    private Integer awayScore;

    // Fields for referee validation
    private String refereeFirstName;
    private String refereeLastName;

    // Fields for captain validation
    private String captainHomeFirstName;
    private String captainHomeLastName;
    private String captainAwayFirstName;
    private String captainAwayLastName;

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getHomeTeam() { return homeTeam; }
    public void setHomeTeam(String homeTeam) { this.homeTeam = homeTeam; }

    public String getAwayTeam() { return awayTeam; }
    public void setAwayTeam(String awayTeam) { this.awayTeam = awayTeam; }

    public LocalDateTime getMatchDate() { return matchDate; }
    public void setMatchDate(LocalDateTime matchDate) { this.matchDate = matchDate; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public Integer getHomeScore() { return homeScore; }
    public void setHomeScore(Integer homeScore) { this.homeScore = homeScore; }

    public Integer getAwayScore() { return awayScore; }
    public void setAwayScore(Integer awayScore) { this.awayScore = awayScore; }

    public String getRefereeFirstName() { return refereeFirstName; }
    public void setRefereeFirstName(String refereeFirstName) { this.refereeFirstName = refereeFirstName; }

    public String getRefereeLastName() { return refereeLastName; }
    public void setRefereeLastName(String refereeLastName) { this.refereeLastName = refereeLastName; }

    public String getCaptainHomeFirstName() { return captainHomeFirstName; }
    public void setCaptainHomeFirstName(String captainHomeFirstName) { this.captainHomeFirstName = captainHomeFirstName; }

    public String getCaptainHomeLastName() { return captainHomeLastName; }
    public void setCaptainHomeLastName(String captainHomeLastName) { this.captainHomeLastName = captainHomeLastName; }

    public String getCaptainAwayFirstName() { return captainAwayFirstName; }
    public void setCaptainAwayFirstName(String captainAwayFirstName) { this.captainAwayFirstName = captainAwayFirstName; }

    public String getCaptainAwayLastName() { return captainAwayLastName; }
    public void setCaptainAwayLastName(String captainAwayLastName) { this.captainAwayLastName = captainAwayLastName; }
}
