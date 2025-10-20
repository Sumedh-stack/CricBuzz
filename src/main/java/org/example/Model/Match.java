package org.example.Model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Match {

    private String match_id;
    private Inning inning1;
    private Inning inning2;
    private Team team1;
    private Team team2;
    private List<String> commentary;
    private INNING_NUMBER currentInning;

}
