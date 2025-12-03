package com.example.dungeon.dto;

import lombok.Data;
import java.util.List;

@Data
public class DungeonEntitiesDto {
    private List<HeroDto> heroes;
    private List<MonsterDto> monsters;
}
