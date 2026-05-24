package com.RBU.controller;

import com.RBU.entity.Team;
import com.RBU.exception.InvalidTeamException;
import com.RBU.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Qualifier;

import java.util.List;

@RestController
@RequestMapping("/api/v1/teams")
public class TeamRestController {

    @Autowired
    private TeamService service;

    @PostMapping
    public ResponseEntity<Team> save(@RequestBody Team t) {
        Team resp = service.save(t);
        return new ResponseEntity<Team>(resp, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Team> findById(@PathVariable String id) {
        Team resp = service.findById(id);
        return new ResponseEntity<Team>(resp, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Team>> list() {
        List<Team> resp = service.list();
        return new ResponseEntity<List<Team>>(resp, HttpStatus.OK);
    }
}