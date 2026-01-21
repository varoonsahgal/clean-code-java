package com.cleancode.ebp.blackjack;

import org.fusesource.jansi.Ansi;

import java.util.List;

public enum Suit {
    HEARTS("♥"), DIAMONDS("♦"), CLUBS("♣"), SPADES("♠");

    public static final List<String> Suits = List.of("♠", "♦", "♥", "♣");

    private final String symbol;

    Suit(String symbol) {

        this.symbol = symbol;
    }

//    public static Suit fromSymbol(String suit) {
//        //here we just need to find a matching Suit enum for the
//        for (Suit s : Suit.values()) {
//            if (s.symbol().equals(suit)) {
//                return s;
//            }
//        }
//
//        // instead of this, lets return a default value so we dont blow up our tests:
//        //throw new IllegalArgumentException("No matching Suit for symbol: " + suit);
//
//        return HEARTS;  // default value to keep things working for now
//
//        //what do we do here??  if there's no matching ENUM??
//        // 1. throw an exception
//        // 2. return null
//        // 3. return a default value
//
//    }

    public String symbol() {
        return symbol;
    }

    Ansi.Color isRed() {
        Ansi.Color cardColor = "♥♦".contains(symbol()) ? Ansi.Color.RED : Ansi.Color.BLACK;
        return cardColor;
    }
}
