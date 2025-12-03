package com.example.dungeon.service;

import com.example.dungeon.dto.HeroDto;
import com.example.dungeon.entity.Hero;
import com.example.dungeon.mapper.HeroMapper;
import com.example.dungeon.repository.HeroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HeroService {
    private final HeroRepository heroRepository;
    private final HeroMapper heroMapper;
    public List<HeroDto> getAll() {
        return heroMapper.toDtoList(heroRepository.findAll());
    }
    public HeroDto getById(Long id) {
        Hero hero = heroRepository.findById(id).orElseThrow();
        return heroMapper.toDto(hero);
    }
    public HeroDto addHero(HeroDto heroDto) {
        Hero saved = heroRepository.save(heroMapper.toEntity(heroDto));
        return heroMapper.toDto(saved);
    }
    public HeroDto updateHero(Long id, HeroDto heroDto) {
        Hero hero = heroRepository.findById(id).orElseThrow();
        hero.setName(heroDto.getName());
        hero.setLevel(heroDto.getLevel());
        Hero updated = heroRepository.save(hero);
        return heroMapper.toDto(updated);
    }
    public void deleteHero(Long id) {
        heroRepository.deleteById(id);
    }
}
