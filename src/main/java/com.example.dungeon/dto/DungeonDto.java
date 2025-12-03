package com.example.dungeon.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DungeonDto {
    private Long id;
    private String name;
    private String difficulty;
}
