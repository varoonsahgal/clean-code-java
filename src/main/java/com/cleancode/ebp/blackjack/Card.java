package com.cleancode.ebp.blackjack;

import org.fusesource.jansi.Ansi;

import static org.fusesource.jansi.Ansi.ansi;

public class Card {

    // why is this code problematic?  why is using a String here a bad idea?
    // because suit can be ANY string, not just valid suits
    // but when we play any card game there are only a limited number of valid suits
    // theres only FOUR valid suits in a standard deck of cards
    // but here we are using a String which can be ANY value
    // un-constrained here means that we are NOT limiting the possible values for suit to
    // just hearts, diamonds, spades, and clubs

    // the issue here is that the COMPILER cannot help us catch errors related to invalid suits
    // so you have to write EXTRA code to validate that the suit is valid
    // and that code often ends up scattered throughout the codebase
    // validation logic might look like this:
    // if (!(suit.equals("♠") || suit.equals("♦") || suit.equals("♥") || suit.equals("♣"))) {
    //     //     throw new IllegalArgumentException("Invalid suit: " + suit);

    // so whats the better way?
    // we can use an ENUM to represent the suit

    // we want to leverage Java's type safety by turning suit into an enum
    // that way the compiler will complain if we try to use an invalid suit anywhere in the code
    private final Suit suit;
    private final String rank;


    // the constructor is like our API to create a Card
    // its the Gateway through which all Card objects are created
    // so we dont immediately want to break existing code that uses this constructor
    // so instead we will use a technique called "scaffolding" wherein we use a temporary solution
    // to bridge the gap between the old code and the new code

    //backwards compatible: GOAL -> get rid of this constructor
    // end goal: to have a constructor that takes Suit enum instead of String
//    public Card(String suit, String rank) {
//        this.suit = Suit.fromSymbol(suit); // this method is scaffolding
//        this.rank = rank;
//    }

    public Card(Suit suit, String rank) {
        this.suit = suit;
        this.rank = rank;
    }

    public int rankValue() {
        if ("JQK".contains(rank)) {
            return 10;
        } else if (rank.equals("A")) {
            return 1;
        } else {
            return Integer.parseInt(rank);
        }
    }

    public String display() {
        String[] lines = new String[7];
        lines[0] = "┌─────────┐";
        lines[1] = String.format("│%s%s       │", rank, rank.equals("10") ? "" : " ");
        lines[2] = "│         │";
        lines[3] = String.format("│    %s    │", suit.symbol());
        lines[4] = "│         │";
        lines[5] = String.format("│       %s%s│", rank.equals("10") ? "" : " ", rank);
        lines[6] = "└─────────┘";

        Ansi.Color cardColor = suit.isRed();
        return ansi()
                .fg(cardColor).toString()
                + String.join(ansi().cursorDown(1)
                                    .cursorLeft(11)
                                    .toString(), lines);
    }

    @Override
    public String toString() {
        return "Card {" +
                "suit=" + suit +
                ", rank=" + rank +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Card card = (Card) o;

        if (!suit.equals(card.suit)) return false;
        return rank.equals(card.rank);
    }

    @Override
    public int hashCode() {
        int result = suit.hashCode();
        result = 31 * result + rank.hashCode();
        return result;
    }
}
