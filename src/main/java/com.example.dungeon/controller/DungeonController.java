package com.example.dungeon.controller;

import com.example.dungeon.dto.DungeonDto;
import com.example.dungeon.dto.DungeonEntitiesDto;
import com.example.dungeon.dto.HeroDto;
import com.example.dungeon.dto.MonsterDto;
import com.example.dungeon.service.DungeonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dungeon/v1")
@RequiredArgsConstructor
public class DungeonController {
    private final DungeonService dungeonService;
//    @GetMapping("/{dungeonId}/heroes")
//    public ResponseEntity<List<HeroDto>> getHeroes(@PathVariable Long dungeonId) {
//        return ResponseEntity.ok(dungeonService.getHeroesByDungeon(dungeonId));
//    }
//    @GetMapping("/{dungeonId}/monsters")
//    public ResponseEntity<List<MonsterDto>> getMonsters(@PathVariable Long dungeonId) {
//        return ResponseEntity.ok(dungeonService.getMonstersByDungeon(dungeonId));
//    }
    @GetMapping("/entities")
    public ResponseEntity<DungeonEntitiesDto> getAllEntities() {
        return ResponseEntity.ok(dungeonService.getAllEntitiesFromAllDungeons());
    }
    @GetMapping("/all")
    public ResponseEntity<List<DungeonDto>> getAll() {
        return ResponseEntity.ok(dungeonService.getAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<DungeonDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(dungeonService.getById(id));
    }
    @PostMapping("/add")
    public ResponseEntity<DungeonDto> addDungeon(@RequestBody DungeonDto dungeonDto) {
        return ResponseEntity.ok(dungeonService.addDungeon(dungeonDto));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<DungeonDto> updateDungeon(@PathVariable Long id, @RequestBody DungeonDto dungeonDto) {
        return ResponseEntity.ok(dungeonService.updateDungeon(id, dungeonDto));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteDungeon(@PathVariable Long id) {
        dungeonService.deleteDungeon(id);
        return ResponseEntity.noContent().build();
    }
}
