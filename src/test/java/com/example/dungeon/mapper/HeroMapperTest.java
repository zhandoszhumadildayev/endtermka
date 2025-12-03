package com.example.dungeon.mapper;

import com.example.dungeon.dto.HeroDto;
import com.example.dungeon.entity.Dungeon;
import com.example.dungeon.entity.Hero;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest(classes = HeroMapperImpl.class)
public class HeroMapperTest {

    @Autowired
    private HeroMapper heroMapper;

    private final Long DUNGEON_ID = 10L;

    @Test
    void convertEntityToDtoTest() {
        Dungeon dungeon = new Dungeon();
        dungeon.setId(DUNGEON_ID);

        Hero entityHero = new Hero();
        entityHero.setId(1L);
        entityHero.setName("Aethas");
        entityHero.setLevel(50);
        entityHero.setDungeon(dungeon);

        HeroDto dtoHero = heroMapper.toDto(entityHero);

        Assertions.assertNotNull(dtoHero);
        Assertions.assertEquals(entityHero.getId(), dtoHero.getId());
        Assertions.assertEquals(entityHero.getName(), dtoHero.getName());
        Assertions.assertEquals(entityHero.getLevel(), dtoHero.getLevel());
        Assertions.assertEquals(entityHero.getDungeon().getId(), dtoHero.getDungeonId());
    }

    @Test
    void convertDtoToEntityTest() {
        HeroDto dtoHero = new HeroDto(1L, "Grommash", 60, DUNGEON_ID);

        Hero entityHero = heroMapper.toEntity(dtoHero);

        Assertions.assertNotNull(entityHero);
        Assertions.assertEquals(dtoHero.getId(), entityHero.getId());
        Assertions.assertEquals(dtoHero.getName(), entityHero.getName());
        Assertions.assertEquals(dtoHero.getLevel(), entityHero.getLevel());
        Assertions.assertNotNull(entityHero.getDungeon());
        Assertions.assertEquals(dtoHero.getDungeonId(), entityHero.getDungeon().getId());
    }

    @Test
    void convertEntityListToDtoListTest() {
        Dungeon dungeon1 = new Dungeon();
        dungeon1.setId(1L);
        Dungeon dungeon2 = new Dungeon();
        dungeon2.setId(2L);

        List<Hero> entityList = new ArrayList<>();
        Hero hero1 = new Hero();
        hero1.setId(1L); hero1.setName("Uther"); hero1.setLevel(45); hero1.setDungeon(dungeon1);
        Hero hero2 = new Hero();
        hero2.setId(2L); hero2.setName("Sylvanas"); hero2.setLevel(55); hero2.setDungeon(dungeon2);

        entityList.add(hero1);
        entityList.add(hero2);

        List<HeroDto> dtoList = heroMapper.toDtoList(entityList);

        Assertions.assertNotNull(dtoList);
        Assertions.assertEquals(entityList.size(), dtoList.size());

        for (int i = 0; i < entityList.size(); i++) {
            Hero entityItem = entityList.get(i);
            HeroDto dtoItem = dtoList.get(i);

            Assertions.assertEquals(entityItem.getId(), dtoItem.getId());
            Assertions.assertEquals(entityItem.getName(), dtoItem.getName());
            Assertions.assertEquals(entityItem.getLevel(), dtoItem.getLevel());
            Assertions.assertEquals(entityItem.getDungeon().getId(), dtoItem.getDungeonId());
        }
    }
}