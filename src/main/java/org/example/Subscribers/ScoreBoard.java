package org.example.Subscribers;

import org.example.Model.INNING_NUMBER;
import org.example.Model.Inning;
import org.example.Model.Match;
import org.example.Publisher.Publisher;

import java.util.List;

public class ScoreBoard implements Subscriber{

    Match match;
    List<Publisher> publishersList;
    public ScoreBoard(List<Publisher> publishers, Match match){
        for(Publisher publisher: publishers){
            publisher.subscribe(this);
        }
        this.publishersList = publishers;
        this.match = match;
    }


    @Override
    public void update(Publisher publisher) {
       Inning producerInning = publisher.getData().getCurrentInning().equals(INNING_NUMBER.FIRST)? publisher.getData().getInning1(): publisher.getData().getInning2();
       Inning currentSubscriberInning = publisher.getData().getCurrentInning().equals(INNING_NUMBER.FIRST)? this.match.getInning1() : this.match.getInning2();
       currentSubscriberInning.setScore(producerInning.getScore());
       currentSubscriberInning.setCurrentBall(producerInning.getCurrentBall());
       currentSubscriberInning.setWicketsFallen(producerInning.getWicketsFallen());
       currentSubscriberInning.setCurrentOver(producerInning.getCurrentOver());
    }



}
