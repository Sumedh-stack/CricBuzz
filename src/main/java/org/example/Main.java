package org.example;

import jakarta.persistence.criteria.CriteriaBuilder;
import org.example.Model.INNING_NUMBER;
import org.example.Model.Inning;
import org.example.Model.Match;
import org.example.Model.Team;
import org.example.Publisher.CricketBoard;
import org.example.Publisher.Publisher;
import org.example.Subscribers.CommentaryBoard;
import org.example.Subscribers.ScoreBoard;
import org.example.Subscribers.Subscriber;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Inning inning1 = new Inning();
        Inning inning2 = new Inning();

        Match publisherMatch = Match.builder().match_id("1").team1(new Team()).team2(new Team())
                .inning1(inning1).inning2(inning2).currentInning(INNING_NUMBER.FIRST).commentary(new ArrayList<>()).build();

        Match subscriberMatch = Match.builder().match_id("1").team1(new Team()).team2(new Team())
                .inning1(inning1).inning2(inning2).currentInning(INNING_NUMBER.FIRST).commentary(new ArrayList<>()).build();


        Publisher cricketBoardPulisher = new CricketBoard();
        Subscriber commentaryBoard = new CommentaryBoard(List.of(cricketBoardPulisher),subscriberMatch) ;
        Subscriber scoreBoard = new ScoreBoard(List.of(cricketBoardPulisher),subscriberMatch) ;


       for(int i=0;i<10;i++){
           publisherMatch.getInning1().setScore(i);
           publisherMatch.getCommentary().add("Commentary "+i);
           cricketBoardPulisher.update(publisherMatch);
       }

        System.out.println(subscriberMatch);

    }
}