package org.example.Publisher;

import org.example.Model.Match;
import org.example.Subscribers.Subscriber;

public interface Publisher {

   void subscribe(Subscriber subscriber);
   void unSubscribe(Subscriber subscriber);
   void notifyAllSubscribers();
   Match getData();
   void update(Match match);
}
