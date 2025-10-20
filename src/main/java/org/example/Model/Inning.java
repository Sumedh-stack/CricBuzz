package org.example.Model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Inning implements Cloneable {
   private int score;
   private int currentOver;
   private int currentBall;
   private int wicketsFallen;

    @Override
    public Inning clone() {
        try {
            Inning clone = (Inning) super.clone();
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
