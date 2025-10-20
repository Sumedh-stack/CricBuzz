package org.example.Subscribers;

import org.example.Model.INNING_NUMBER;
import org.example.Model.Inning;
import org.example.Model.Match;
import org.example.Publisher.Publisher;

import java.util.ArrayList;
import java.util.List;

public class CommentaryBoard implements Subscriber{

    Match match;
    List<Publisher> publishersList;
    public CommentaryBoard(List<Publisher> publishers, Match match){
        for(Publisher publisher: publishers){
            publisher.subscribe(this);
        }
        this.publishersList = publishers;
        this.match = match;
    }

    @Override
    public void update(Publisher publisher) {

        int commentryListSize =  this.match.getCommentary().size();
        List<String> publisherCommentary = publisher.getData().getCommentary();
        for(int i=commentryListSize;i<publisherCommentary.size();i++){
            this.match.getCommentary().add(publisherCommentary.get(i));
        }
    }

}
