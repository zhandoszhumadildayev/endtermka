package com.example.dungeon.service;

import com.example.dungeon.dto.MonsterDto;
import com.example.dungeon.entity.Dungeon;
import com.example.dungeon.entity.Monster;
import com.example.dungeon.repository.DungeonRepository;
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
public class MonsterServiceTest {

    @Autowired
    private MonsterService monsterService;

    @Autowired
    private MonsterRepository monsterRepository;

    @Autowired
    private DungeonRepository dungeonRepository;

    private Dungeon defaultDungeon;

    private Dungeon createTestDungeon() {
        Dungeon dungeon = new Dungeon();
        dungeon.setName("Setup Dungeon");
        dungeon.setDifficulty("EASY");
        return dungeonRepository.save(dungeon);
    }

    @BeforeEach
    void setUp() {
        if (defaultDungeon == null) {
            defaultDungeon = createTestDungeon();
        }

        if (monsterRepository.count() < 2) {
            Monster m1 = new Monster();
            m1.setName("TestMonsterA");
            m1.setPower(10);
            m1.setDungeon(defaultDungeon);
            monsterRepository.save(m1);

            Monster m2 = new Monster();
            m2.setName("TestMonsterB");
            m2.setPower(20);
            m2.setDungeon(defaultDungeon);
            monsterRepository.save(m2);
        }
    }

    @Test
    void getAllTest() {
        List<MonsterDto> monsterDtos = monsterService.getAll();

        Assertions.assertNotNull(monsterDtos);
        Assertions.assertFalse(monsterDtos.isEmpty());
        Assertions.assertTrue(monsterDtos.size() >= 2);
    }

    @Test
    void getByIdTest_Success() {
        Long existingId = monsterRepository.findAll().get(0).getId();

        MonsterDto monsterDto = monsterService.getById(existingId);

        Assertions.assertNotNull(monsterDto);
        Assertions.assertEquals(existingId, monsterDto.getId());
    }

    @Test
    void getByIdTest_NotFound() {
        Assertions.assertThrows(NoSuchElementException.class, () -> monsterService.getById(-1L));
    }

    @Test
    void addMonsterTest() {

        MonsterDto monsterToAdd = new MonsterDto(null, "NewMonster", 50, defaultDungeon.getId());

        MonsterDto createdMonster = monsterService.addMonster(monsterToAdd);

        Assertions.assertNotNull(createdMonster);
        Assertions.assertNotNull(createdMonster.getId());
        Assertions.assertEquals("NewMonster", createdMonster.getName());
        Assertions.assertEquals(defaultDungeon.getId(), createdMonster.getDungeonId());
        MonsterDto foundMonster = monsterService.getById(createdMonster.getId());
        Assertions.assertNotNull(foundMonster);
    }

    @Test
    void updateMonsterTest() {
        Long idToUpdate = monsterRepository.findAll().get(0).getId();

        MonsterDto updatedData = new MonsterDto(idToUpdate, "SuperUpdatedMonster", 99, defaultDungeon.getId());

        MonsterDto updated = monsterService.updateMonster(idToUpdate, updatedData);

        Assertions.assertNotNull(updated);
        Assertions.assertEquals("SuperUpdatedMonster", updated.getName());
        Assertions.assertEquals(99, updated.getPower());

        Assertions.assertEquals(defaultDungeon.getId(), updated.getDungeonId());

        MonsterDto changedMonster = monsterService.getById(idToUpdate);
        Assertions.assertEquals("SuperUpdatedMonster", changedMonster.getName());
    }

    @Test
    void deleteMonsterTest() {
        Random random = new Random();
        List<Monster> allMonsters = monsterRepository.findAll();
        Long idToDelete = allMonsters.get(random.nextInt(allMonsters.size())).getId();

        monsterService.deleteMonster(idToDelete);

        Assertions.assertThrows(NoSuchElementException.class, () -> monsterService.getById(idToDelete));
    }
}