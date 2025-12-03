package com.example.dungeon.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
@Table(name = "t_dungeon")
public class Dungeon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String difficulty;

    @OneToMany(mappedBy = "dungeon", cascade = CascadeType.ALL)
    private List<Hero> heroes;

    @OneToMany(mappedBy = "dungeon", cascade = CascadeType.ALL)
    private List<Monster> monsters;
}
