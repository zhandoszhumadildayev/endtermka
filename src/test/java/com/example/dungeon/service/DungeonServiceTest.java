package com.example.dungeon.service;

import com.example.dungeon.dto.DungeonDto;
import com.example.dungeon.dto.DungeonEntitiesDto;
import com.example.dungeon.entity.Dungeon;
import com.example.dungeon.entity.Hero;
import com.example.dungeon.entity.Monster;
import com.example.dungeon.repository.DungeonRepository;
import com.example.dungeon.repository.HeroRepository;
import com.example.dungeon.repository.MonsterRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

@SpringBootTest
@Transactional
public class DungeonServiceTest{

    @Autowired
    private DungeonService dungeonService;

    @Autowired
    private DungeonRepository dungeonRepository;

    @Autowired
    private HeroRepository heroRepository;

    @Autowired
    private MonsterRepository monsterRepository;

    @BeforeEach
    void setUp(){
        if (dungeonRepository.count() == 0){
            Dungeon d1 = new Dungeon();
            d1.setName("Dungeon A");
            d1.setDifficulty("EASY");
            dungeonRepository.save(d1);

            Dungeon d2 = new Dungeon();
            d2.setName("Dungeon B");
            d2.setDifficulty("HARD");
            dungeonRepository.save(d2);

            Hero h1 = new Hero();
            h1.setName("TestHero1");
            h1.setLevel(1);
            h1.setDungeon(d1);
            heroRepository.save(h1);

            Monster m1 = new Monster();
            m1.setName("TestMonster1");
            m1.setPower(50);
            m1.setDungeon(d1);
            monsterRepository.save(m1);
        }
    }

    @Test
    void getAllTest(){
        List<DungeonDto> dungeonDtos = dungeonService.getAll();

        Assertions.assertNotNull(dungeonDtos);
        Assertions.assertTrue(dungeonDtos.size() >= 2);
        Assertions.assertFalse(dungeonDtos.isEmpty());
    }

    @Test
    void getByIdTest_Success(){
        Long existingId = dungeonRepository.findAll().get(0).getId();

        DungeonDto dungeonDto = dungeonService.getById(existingId);

        Assertions.assertNotNull(dungeonDto);
        Assertions.assertEquals(existingId, dungeonDto.getId());
    }

    @Test
    void getByIdTest_NotFound(){
        Assertions.assertThrows(NoSuchElementException.class, () -> dungeonService.getById(-1L));
    }

    @Test
    void addDungeonTest(){
        DungeonDto dungeonToAdd = new DungeonDto(null, "New Dungeon C", "INSANE");

        DungeonDto createdDungeon = dungeonService.addDungeon(dungeonToAdd);

        Assertions.assertNotNull(createdDungeon);
        Assertions.assertNotNull(createdDungeon.getId());
        Assertions.assertEquals("New Dungeon C", createdDungeon.getName());
        Assertions.assertEquals("INSANE", createdDungeon.getDifficulty());

        DungeonDto foundDungeon = dungeonService.getById(createdDungeon.getId());
        Assertions.assertNotNull(foundDungeon);
    }

    @Test
    void updateDungeonTest(){
        Long idToUpdate = dungeonRepository.findAll().get(0).getId();

        DungeonDto updatedData = new DungeonDto(idToUpdate, "Updated Name", "MEDIUM");

        DungeonDto updated = dungeonService.updateDungeon(idToUpdate, updatedData);

        Assertions.assertNotNull(updated);
        Assertions.assertEquals("Updated Name", updated.getName());
        Assertions.assertEquals("MEDIUM", updated.getDifficulty());

        DungeonDto changedDungeon = dungeonService.getById(idToUpdate);
        Assertions.assertEquals("Updated Name", changedDungeon.getName());
    }

    @Test
    void deleteDungeonTest() {
        Random random = new Random();
        List<Dungeon> allDungeons = dungeonRepository.findAll();
        Long idToDelete = allDungeons.get(random.nextInt(allDungeons.size())).getId();

        dungeonService.deleteDungeon(idToDelete);

        Assertions.assertThrows(NoSuchElementException.class, () -> dungeonService.getById(idToDelete));
    }

    @Test
    void getAllEntitiesFromAllDungeonsTest() {
        DungeonEntitiesDto entitiesDto = dungeonService.getAllEntitiesFromAllDungeons();

        Assertions.assertNotNull(entitiesDto);
        Assertions.assertNotNull(entitiesDto.getHeroes());
        Assertions.assertNotNull(entitiesDto.getMonsters());

        Assertions.assertFalse(entitiesDto.getHeroes().isEmpty());
        Assertions.assertFalse(entitiesDto.getMonsters().isEmpty());

        Assertions.assertTrue(entitiesDto.getHeroes().size() >= 1);
        Assertions.assertTrue(entitiesDto.getMonsters().size() >= 1);
    }
}