package com.poker.service;

import com.object.Card;
import com.object.PokerHand;
import com.poker.entity.PokerHandEntity;
import com.poker.repository.PokerHandRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class HandService {
    private static final String[] VALUES = {
            "2", "3", "4", "5", "6", "7", "8", "9", "t",
            "j", "q", "k", "a"
    };
    private static final String[] SUITS = {
            "h", "s", "r", "k"
    };

    @Autowired
    private PokerHandRepo repository;

    public List<Card> createHand() {
        List<Card> deck = new ArrayList<>();
        for (String suit : SUITS) {
            for (String value : VALUES) {
                deck.add(new Card (value, suit));
            }
        }
        Collections.shuffle(deck);
        return deck.subList(0, 5);
    }

    public String analyseHand(List<Card> hand) {
        Map<String, Integer> valueCounts = new HashMap<>();
        Map<String, Integer> suitCounts = new HashMap<>();
        List<Integer> cardRanks = new ArrayList<>();

        Map<String, Integer> valueToRank = new HashMap<>();
        for (int i = 0; i < VALUES.length; i++) {
            valueToRank.put(VALUES[i], i + 2);
        }

        for (Card card : hand) {
            String val = card.getValue().toLowerCase();
            String suit = card.getSuit().toLowerCase();

            valueCounts.merge(val, 1, Integer::sum);
            suitCounts.merge(suit, 1, Integer::sum);
            Integer rank = valueToRank.get(val);

            if (rank != null) {
                cardRanks.add(rank);
            } else {
                throw new IllegalArgumentException("Unknown card value : " + val);
            }
        }

        Collections.sort(cardRanks);

        boolean isStraight = true;
        for (int i = 0; i < cardRanks.size() - 1; i++) {
            if (cardRanks.get(i + 1) != cardRanks.get(i) + 1) {
                isStraight = false;
                break;
            }
        }

        // Special case: Ace can be low in A-2-3-4-5
        if (!isStraight && cardRanks.contains(14)) {
            List<Integer> lowAce = new ArrayList<>(cardRanks);
            lowAce.remove(Integer.valueOf(14));
            lowAce.add(0, 1); // Ace comme 1
            Collections.sort(lowAce);
            isStraight = true;
            for (int i = 0; i < lowAce.size() - 1; i++) {
                if (lowAce.get(i + 1) != lowAce.get(i) + 1) {
                    isStraight = false;
                    break;
                }
            }
        }

        boolean isFlush = suitCounts.values().stream().anyMatch(count -> count == 5);

        Collection<Integer> counts = valueCounts.values();
        boolean four = counts.contains(4);
        boolean three = counts.contains(3);
        long pairs = counts.stream().filter(c -> c == 2).count();

        if (isStraight && isFlush) return "Straight Flush";
        if (four) return "Four of a Kind";
        if (three && pairs == 1) return "Full House";
        if (isFlush) return "Flush";
        if (isStraight) return "Straight";
        if (three) return "Three of a Kind";
        if (pairs == 2) return "Two Pair";
        if (pairs == 1) return "Pair";
        return "High Card";
    }

    public PokerHand createAndSaveHand() {
        List<Card> hand = createHand();
        String analysis = analyseHand(hand);

        List<String> cardStrings = hand.stream()
                .map(card -> card.getValue() + card.getSuit())
                .toList();

        repository.save(new PokerHandEntity(cardStrings, analysis));

        return new PokerHand(hand, analysis);
    }

}
