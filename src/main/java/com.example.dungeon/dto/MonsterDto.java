package com.example.dungeon.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MonsterDto {
    private Long id;
    private String name;
    private int power;
    private Long dungeonId;
}
