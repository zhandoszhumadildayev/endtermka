package com.example.dungeon.mapper;

import com.example.dungeon.dto.HeroDto;
import com.example.dungeon.entity.Hero;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring")
public interface HeroMapper {

    @Mapping(target = "dungeonId", source = "dungeon.id")
    HeroDto toDto(Hero hero);

    @Mapping(target = "dungeon.id", source = "dungeonId")
    Hero toEntity(HeroDto heroDto);

    List<HeroDto> toDtoList(List<Hero> heroes);
}
