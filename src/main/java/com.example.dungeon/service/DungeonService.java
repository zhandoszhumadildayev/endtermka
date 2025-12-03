package com.example.dungeon.service;

import com.example.dungeon.dto.DungeonDto;
import com.example.dungeon.dto.DungeonEntitiesDto;
import com.example.dungeon.dto.HeroDto;
import com.example.dungeon.dto.MonsterDto;
import com.example.dungeon.entity.Dungeon;
import com.example.dungeon.mapper.DungeonMapper;
import com.example.dungeon.mapper.HeroMapper;
import com.example.dungeon.mapper.MonsterMapper;
import com.example.dungeon.repository.DungeonRepository;
import com.example.dungeon.repository.HeroRepository;
import com.example.dungeon.repository.MonsterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DungeonService {

    private final DungeonRepository dungeonRepository;
    private final HeroRepository heroRepository;
    private final MonsterRepository monsterRepository;
    private final DungeonMapper dungeonMapper;
    private final HeroMapper heroMapper;
    private final MonsterMapper monsterMapper;

    public DungeonEntitiesDto getAllEntitiesFromAllDungeons() {
        DungeonEntitiesDto dto = new DungeonEntitiesDto();
        dto.setHeroes(heroMapper.toDtoList(heroRepository.findAll()));
        dto.setMonsters(monsterMapper.toDtoList(monsterRepository.findAll()));
        return dto;
    }
    public List<DungeonDto> getAll() {
        return dungeonMapper.toDtoList(dungeonRepository.findAll());
    }

    public DungeonDto getById(Long id) {
        Dungeon dungeon = dungeonRepository.findById(id).orElseThrow();
        return dungeonMapper.toDto(dungeon);
    }

    public DungeonDto addDungeon(DungeonDto dungeonDto) {
        Dungeon saved = dungeonRepository.save(dungeonMapper.toEntity(dungeonDto));
        return dungeonMapper.toDto(saved);
    }

    public DungeonDto updateDungeon(Long id, DungeonDto dungeonDto) {
        Dungeon dungeon = dungeonRepository.findById(id).orElseThrow();
        dungeon.setName(dungeonDto.getName());
        dungeon.setDifficulty(dungeonDto.getDifficulty());
        Dungeon updated = dungeonRepository.save(dungeon);
        return dungeonMapper.toDto(updated);
    }

    public void deleteDungeon(Long id) {
        dungeonRepository.deleteById(id);
    }
}
