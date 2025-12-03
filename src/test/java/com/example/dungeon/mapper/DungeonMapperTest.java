package com.example.dungeon.mapper;

import com.example.dungeon.dto.DungeonDto;
import com.example.dungeon.entity.Dungeon;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest(classes = DungeonMapperImpl.class)
public class DungeonMapperTest {

    @Autowired
    private DungeonMapper dungeonMapper;

    @Test
    void convertEntityToDtoTest() {
        Dungeon entityDungeon = new Dungeon();
        entityDungeon.setId(1L);
        entityDungeon.setName("Blackrock Depths");
        entityDungeon.setDifficulty("Medium");

        DungeonDto dtoDungeon = dungeonMapper.toDto(entityDungeon);

        Assertions.assertNotNull(dtoDungeon);
        Assertions.assertEquals(entityDungeon.getId(), dtoDungeon.getId());
        Assertions.assertEquals(entityDungeon.getName(), dtoDungeon.getName());
        Assertions.assertEquals(entityDungeon.getDifficulty(), dtoDungeon.getDifficulty());
    }

    @Test
    void convertDtoToEntityTest() {
        DungeonDto dtoDungeon = new DungeonDto(2L, "Scholomance", "Hard");

        Dungeon entityDungeon = dungeonMapper.toEntity(dtoDungeon);

        Assertions.assertNotNull(entityDungeon);
        Assertions.assertEquals(dtoDungeon.getId(), entityDungeon.getId());
        Assertions.assertEquals(dtoDungeon.getName(), entityDungeon.getName());
        Assertions.assertEquals(dtoDungeon.getDifficulty(), entityDungeon.getDifficulty());
    }

    @Test
    void convertEntityListToDtoListTest() {
        List<Dungeon> entityList = new ArrayList<>();
        Dungeon d1 = new Dungeon();
        d1.setId(3L); d1.setName("Ragefire Chasm"); d1.setDifficulty("Easy");
        Dungeon d2 = new Dungeon();
        d2.setId(4L); d2.setName("Dire Maul"); d2.setDifficulty("Medium");

        entityList.add(d1);
        entityList.add(d2);

        List<DungeonDto> dtoList = dungeonMapper.toDtoList(entityList);

        Assertions.assertNotNull(dtoList);
        Assertions.assertEquals(entityList.size(), dtoList.size());

        for (int i = 0; i < entityList.size(); i++) {
            Dungeon entityItem = entityList.get(i);
            DungeonDto dtoItem = dtoList.get(i);

            Assertions.assertEquals(entityItem.getId(), dtoItem.getId());
            Assertions.assertEquals(entityItem.getName(), dtoItem.getName());
            Assertions.assertEquals(entityItem.getDifficulty(), dtoItem.getDifficulty());
        }
    }
}