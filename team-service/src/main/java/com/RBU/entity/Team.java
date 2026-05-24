package com.RBU.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "teams")
public class Team {

    @Id
    @Column(name = "team_id", length = 5)
    private String teamId;

    @Column(name = "team_name", length = 30)
    private String teamName;

    @Column(name = "owner", length = 20)
    private String owner;

    public Team(String teamId, String teamName, String owner) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.owner = owner;
    }

    public Team() {
        super();
    }

    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }
}
