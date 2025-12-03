package com.example.dungeon.repository;

import com.example.dungeon.entity.Dungeon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DungeonRepository extends JpaRepository<Dungeon, Long> {
}
