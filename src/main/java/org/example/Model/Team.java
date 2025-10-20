package org.example.Model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
public class Team {

    private String team_id;
    private List<Player> playerList;

}
