package com.example.dungeon.mapper;

import com.example.dungeon.dto.DungeonDto;
import com.example.dungeon.entity.Dungeon;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface DungeonMapper {
    DungeonDto toDto(Dungeon dungeon);
    Dungeon toEntity(DungeonDto dungeonDto);
    List<DungeonDto> toDtoList(List<Dungeon> dungeonList);
}
