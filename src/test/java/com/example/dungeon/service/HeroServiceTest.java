package com.example.dungeon.service;

import com.example.dungeon.dto.HeroDto;
import com.example.dungeon.entity.Dungeon;
import com.example.dungeon.entity.Hero;
import com.example.dungeon.repository.DungeonRepository;
import com.example.dungeon.repository.HeroRepository;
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
public class HeroServiceTest {

    @Autowired
    private HeroService heroService;

    @Autowired
    private HeroRepository heroRepository;

    @Autowired
    private DungeonRepository dungeonRepository;

    private Dungeon defaultDungeon;

    private Dungeon createTestDungeon(String name) {
        Dungeon dungeon = new Dungeon();
        dungeon.setName(name);
        dungeon.setDifficulty("Test");
        return dungeonRepository.save(dungeon);
    }

    @BeforeEach
    void setUp() {
        if (defaultDungeon == null) {
            defaultDungeon = createTestDungeon("Setup Dungeon");
        }
        if (heroRepository.count() == 0) {
            Hero h1 = new Hero();
            h1.setName("TestHero1");
            h1.setLevel(10);
            h1.setDungeon(defaultDungeon);
            heroRepository.save(h1);

            Hero h2 = new Hero();
            h2.setName("TestHero2");
            h2.setLevel(20);
            h2.setDungeon(defaultDungeon);
            heroRepository.save(h2);
        }
    }

    @Test
    void getAllTest() {
        List<HeroDto> heroDtos = heroService.getAll();

        Assertions.assertNotNull(heroDtos);
        Assertions.assertFalse(heroDtos.isEmpty());
        Assertions.assertTrue(heroDtos.size() >= 2);

        for (HeroDto itemDto : heroDtos) {
            Assertions.assertNotNull(itemDto.getId());
            Assertions.assertNotNull(itemDto.getName());
            Assertions.assertNotNull(itemDto.getLevel());
        }
    }

    @Test
    void getByIdTest_Success() {
        Long existingId = heroRepository.findAll().get(0).getId();

        HeroDto heroDto = heroService.getById(existingId);

        Assertions.assertNotNull(heroDto);
        Assertions.assertEquals(existingId, heroDto.getId());
    }

    @Test
    void getByIdTest_NotFound() {
        Assertions.assertThrows(NoSuchElementException.class, () -> heroService.getById(-1L));
    }

    @Test
    void addHeroTest() {
        HeroDto heroToAdd = new HeroDto(null, "NewHero", 15, defaultDungeon.getId());

        HeroDto createdHero = heroService.addHero(heroToAdd);

        Assertions.assertNotNull(createdHero);
        Assertions.assertNotNull(createdHero.getId());

        Assertions.assertEquals(heroToAdd.getName(), createdHero.getName());
        Assertions.assertEquals(heroToAdd.getLevel(), createdHero.getLevel());
        Assertions.assertEquals(defaultDungeon.getId(), createdHero.getDungeonId());

        HeroDto foundHero = heroService.getById(createdHero.getId());
        Assertions.assertNotNull(foundHero);
    }

    @Test
    void updateHeroTest() {
        Long idToUpdate = heroRepository.findAll().get(0).getId();
        int initialCount = heroRepository.findAll().size();

        HeroDto updatedData = new HeroDto(idToUpdate, "SuperUpdated", 99, defaultDungeon.getId());

        HeroDto updated = heroService.updateHero(idToUpdate, updatedData);

        Assertions.assertNotNull(updated);
        Assertions.assertEquals(idToUpdate, updated.getId());
        Assertions.assertEquals("SuperUpdated", updated.getName());
        Assertions.assertEquals(99, updated.getLevel());

        HeroDto changedHero = heroService.getById(idToUpdate);
        Assertions.assertEquals("SuperUpdated", changedHero.getName());
        Assertions.assertEquals(99, changedHero.getLevel());

        Assertions.assertEquals(initialCount, heroRepository.findAll().size());
    }

    @Test
    void deleteHeroTest() {
        Random random = new Random();
        List<Hero> allHeroes = heroRepository.findAll();
        Long idToDelete = allHeroes.get(random.nextInt(allHeroes.size())).getId();

        heroService.deleteHero(idToDelete);

        Assertions.assertThrows(NoSuchElementException.class, () -> heroService.getById(idToDelete));
    }
}