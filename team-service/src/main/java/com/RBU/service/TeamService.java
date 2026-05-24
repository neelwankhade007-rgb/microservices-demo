package com.RBU.service;

import com.RBU.entity.Team;
import com.RBU.exception.InvalidTeamException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface TeamService {

    Team save(Team t);

    Team findById(String id) throws InvalidTeamException;

    List<Team> list();


}
