package org.example.Publisher;

import lombok.Data;
import org.example.Model.Match;
import org.example.Subscribers.Subscriber;

import java.util.ArrayList;
import java.util.List;

@Data
public class CricketBoard implements Publisher{

    private Match match;

    private List<Subscriber> subscriberList;
    public CricketBoard(){
        this.subscriberList = new ArrayList<>();
        this.match = null;
    }

    @Override
    public void subscribe(Subscriber subscriber) {
        subscriberList.add(subscriber);
    }

    @Override
    public void unSubscribe(Subscriber subscriber) {
        subscriberList.remove(subscriber);
    }

    @Override
    public void notifyAllSubscribers() {
         subscriberList.forEach(subscriber -> subscriber.update(this));
    }

    @Override
    public Match getData() {
        return this.match;
    }

    public void update(Match match){
        this.match = match;
        notifyAllSubscribers();
    }



}
