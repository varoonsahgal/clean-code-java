package com.cleancode.ebp.blackjack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {

    // now that this constant is static, we can move it to the Suit enum
    // we will do that in the next refactoring step

    private final List<Card> cards = new ArrayList<>();

    public Deck() {
        List<String> cardValues = List.of("A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K");
        // this code really belongs in Suit:
        // this is a code smell called FEATURE ENVY:
        // the reason this code is here was because we did not really know where to put it
        // before we had the SUIT enum:

        // we want to move this to our Suit enum
        for (Suit suit : Suit.values()) {
            for (String cardValue : cardValues) {
                cards.add(new Card(suit, cardValue));
            }
        }
        Collections.shuffle(cards);
    }

    public int size() {
        return cards.size();
    }

    public Card draw() {
        return cards.remove(0);
    }
}
