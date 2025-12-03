package com.example.dungeon.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HeroDto {
    private Long id;
    private String name;
    private int level;
    private Long dungeonId;
}
