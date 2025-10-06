package com.poker.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class PokerHandEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> cards; // ["tk", "4h", "8s", "3r", "9h"]

    private String category;

    public PokerHandEntity() {}

    public PokerHandEntity(List<String> cards, String category) {
        this.cards = cards;
        this.category = category;
    }

    public Long getId() { return id; }
    public List<String> getCards() { return cards; }
    public String getCategory() { return category; }

    public void setId(Long id) { this.id = id; }
    public void setCards(List<String> cards) { this.cards = cards; }
    public void setCategory(String category) { this.category = category; }
}
