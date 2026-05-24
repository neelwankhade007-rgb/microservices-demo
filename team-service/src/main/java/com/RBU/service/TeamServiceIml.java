package com.RBU.service;

import com.RBU.entity.Team;
import com.RBU.exception.InvalidTeamException;
import com.RBU.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TeamServiceIml implements TeamService {

    @Autowired
    private TeamRepository repo;

    @Override
    public Team save(Team t) {
        return repo.save(t);
    }

    @Override
    public Team findById(String id) throws InvalidTeamException {
        return repo.findById(id).orElseThrow(() -> new InvalidTeamException("Team Not Found with ID: " + id));
    }

    @Override
    public List<Team> list() {
        return repo.findAll();
    }
}
