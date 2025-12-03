package com.example.dungeon.service;

import com.example.dungeon.dto.MonsterDto;
import com.example.dungeon.entity.Monster;
import com.example.dungeon.mapper.MonsterMapper;
import com.example.dungeon.repository.MonsterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MonsterService {
    private final MonsterRepository monsterRepository;
    private final MonsterMapper monsterMapper;
    public List<MonsterDto> getAll() {
        return monsterMapper.toDtoList(monsterRepository.findAll());
    }
    public MonsterDto getById(Long id) {
        Monster monster = monsterRepository.findById(id).orElseThrow();
        return monsterMapper.toDto(monster);
    }
    public MonsterDto addMonster(MonsterDto monsterDto) {
        Monster saved = monsterRepository.save(monsterMapper.toEntity(monsterDto));
        return monsterMapper.toDto(saved);
    }
    public MonsterDto updateMonster(Long id, MonsterDto monsterDto) {
        Monster monster = monsterRepository.findById(id).orElseThrow();
        monster.setName(monsterDto.getName());
        monster.setPower(monsterDto.getPower());
        Monster updated = monsterRepository.save(monster);
        return monsterMapper.toDto(updated);
    }
    public void deleteMonster(Long id) {
        monsterRepository.deleteById(id);
    }
}
