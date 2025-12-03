package com.example.dungeon.controller;

import com.example.dungeon.dto.HeroDto;
import com.example.dungeon.service.HeroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/hero/v1")
@RequiredArgsConstructor
public class HeroController {
    private final HeroService heroService;
    @GetMapping("/all")
    public ResponseEntity<List<HeroDto>> getAll() {
        return ResponseEntity.ok(heroService.getAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<HeroDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(heroService.getById(id));
    }
    @PostMapping("/add")
    public ResponseEntity<HeroDto> addHero(@RequestBody HeroDto heroDto) {
        return ResponseEntity.ok(heroService.addHero(heroDto));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<HeroDto> updateHero(@PathVariable Long id, @RequestBody HeroDto heroDto) {
        return ResponseEntity.ok(heroService.updateHero(id, heroDto));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteHero(@PathVariable Long id) {
        heroService.deleteHero(id);
        return ResponseEntity.noContent().build();
    }
}
