package com.example.dungeon.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "t_monster")
public class Monster{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int power;

    @ManyToOne
    @JoinColumn(name = "dungeon_id")
    private Dungeon dungeon;
}
