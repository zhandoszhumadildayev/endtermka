package com.example.dungeon.mapper;

import com.example.dungeon.dto.MonsterDto;
import com.example.dungeon.entity.Dungeon;
import com.example.dungeon.entity.Monster;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest(classes = MonsterMapperImpl.class)
public class MonsterMapperTest {

    @Autowired
    private MonsterMapper monsterMapper;

    private final Long DUNGEON_ID = 20L;

    @Test
    void convertEntityToDtoTest() {
        Dungeon dungeon = new Dungeon();
        dungeon.setId(DUNGEON_ID);

        Monster entityMonster = new Monster();
        entityMonster.setId(1L);
        entityMonster.setName("Ghoul");
        entityMonster.setPower(150);
        entityMonster.setDungeon(dungeon);

        MonsterDto dtoMonster = monsterMapper.toDto(entityMonster);

        Assertions.assertNotNull(dtoMonster);
        Assertions.assertEquals(entityMonster.getId(), dtoMonster.getId());
        Assertions.assertEquals(entityMonster.getName(), dtoMonster.getName());
        Assertions.assertEquals(entityMonster.getPower(), dtoMonster.getPower());
        Assertions.assertEquals(entityMonster.getDungeon().getId(), dtoMonster.getDungeonId());
    }

    @Test
    void convertDtoToEntityTest() {
        MonsterDto dtoMonster = new MonsterDto(2L, "Fallen", 200, DUNGEON_ID);

        Monster entityMonster = monsterMapper.toEntity(dtoMonster);

        Assertions.assertNotNull(entityMonster);
        Assertions.assertEquals(dtoMonster.getId(), entityMonster.getId());
        Assertions.assertEquals(dtoMonster.getName(), entityMonster.getName());
        Assertions.assertEquals(dtoMonster.getPower(), entityMonster.getPower());
        Assertions.assertNotNull(entityMonster.getDungeon());
        Assertions.assertEquals(dtoMonster.getDungeonId(), entityMonster.getDungeon().getId());
    }

    @Test
    void convertEntityListToDtoListTest() {
        Dungeon dungeon1 = new Dungeon();
        dungeon1.setId(1L);
        Dungeon dungeon2 = new Dungeon();
        dungeon2.setId(2L);

        List<Monster> entityList = new ArrayList<>();
        Monster m1 = new Monster();
        m1.setId(3L); m1.setName("Skeleton"); m1.setPower(100); m1.setDungeon(dungeon1);
        Monster m2 = new Monster();
        m2.setId(4L); m2.setName("Zombie"); m2.setPower(120); m2.setDungeon(dungeon2);

        entityList.add(m1);
        entityList.add(m2);

        List<MonsterDto> dtoList = monsterMapper.toDtoList(entityList);

        Assertions.assertNotNull(dtoList);
        Assertions.assertEquals(entityList.size(), dtoList.size());

        for (int i = 0; i < entityList.size(); i++) {
            Monster entityItem = entityList.get(i);
            MonsterDto dtoItem = dtoList.get(i);

            Assertions.assertEquals(entityItem.getId(), dtoItem.getId());
            Assertions.assertEquals(entityItem.getName(), dtoItem.getName());
            Assertions.assertEquals(entityItem.getPower(), dtoItem.getPower());
            Assertions.assertEquals(entityItem.getDungeon().getId(), dtoItem.getDungeonId());
        }
    }
}