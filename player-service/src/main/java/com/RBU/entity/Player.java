package com.RBU.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "players")
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int jerseyNo;

    @Column(name = "player_name", length = 30)
    private String name;

    @Column(name = "role", length = 20)
    private String role;

    @Column(name = "team_id", length = 5)
    private String teamId;

    public Player(int jerseyNo, String name, String role, String teamId) {
        this.jerseyNo = jerseyNo;
        this.name = name;
        this.role = role;
        this.teamId = teamId;
    }

    public Player() {
        super();
    }

    public int getJerseyNo() {
        return jerseyNo;
    }

    public void setJerseyNo(int jerseyNo) {
        this.jerseyNo = jerseyNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }
}
