package com.poker.controller;

import com.object.PokerHand;
import com.poker.entity.PokerHandEntity;
import com.poker.repository.PokerHandRepo;
import com.poker.service.HandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/poker")
public class HandController {

    @Autowired
    private HandService handService;

    @Autowired
    private PokerHandRepo repository;

    @GetMapping("/create_hand")
    public PokerHand createHand() {
        return handService.createAndSaveHand();
    }

    @GetMapping("/hands")
    public List<PokerHandEntity> getAllHands() {
        return repository.findAll();
    }
}
