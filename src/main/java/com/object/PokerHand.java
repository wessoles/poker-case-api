package com.object;

import java.util.List;

public class PokerHand {
    private List<Card> hand;
    private String analysis;

    public PokerHand(List<Card> hand, String analysis) {
        this.hand = hand;
        this.analysis = analysis;
    }

    public List<Card> getHand() {
        return hand;
    }

    public String getAnalysis() {
        return analysis;
    }
}
