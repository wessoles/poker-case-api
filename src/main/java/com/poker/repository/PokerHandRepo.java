package com.poker.repository;

import com.poker.entity.PokerHandEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PokerHandRepo extends JpaRepository<PokerHandEntity, Long> {
}