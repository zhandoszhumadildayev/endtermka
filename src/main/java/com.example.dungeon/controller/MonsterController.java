package com.example.dungeon.controller;

import com.example.dungeon.dto.MonsterDto;
import com.example.dungeon.service.MonsterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/monster/v1")
@RequiredArgsConstructor
public class MonsterController {

    private final MonsterService monsterService;

    @GetMapping("/all")
    public ResponseEntity<List<MonsterDto>> getAll() {
        return ResponseEntity.ok(monsterService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MonsterDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(monsterService.getById(id));
    }

    @PostMapping("/add")
    public ResponseEntity<MonsterDto> addMonster(@RequestBody MonsterDto monsterDto) {
        return ResponseEntity.ok(monsterService.addMonster(monsterDto));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<MonsterDto> updateMonster(@PathVariable Long id, @RequestBody MonsterDto monsterDto) {
        return ResponseEntity.ok(monsterService.updateMonster(id, monsterDto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteMonster(@PathVariable Long id) {
        monsterService.deleteMonster(id);
        return ResponseEntity.noContent().build();
    }
}
