package com.example.dungeon.mapper;

import com.example.dungeon.dto.MonsterDto;
import com.example.dungeon.entity.Monster;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MonsterMapper{

    @Mapping(target = "dungeonId", source = "dungeon.id")
    MonsterDto toDto(Monster monster);

    @Mapping(target = "dungeon.id", source = "dungeonId")
    Monster toEntity(MonsterDto monsterDto);

    List<MonsterDto> toDtoList(List<Monster> monsters);

}
