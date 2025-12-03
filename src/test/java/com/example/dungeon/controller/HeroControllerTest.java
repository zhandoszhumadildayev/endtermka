package com.example.dungeon.controller;

import com.example.dungeon.dto.HeroDto;
import com.example.dungeon.entity.Dungeon;
import com.example.dungeon.repository.DungeonRepository;
import com.example.dungeon.service.HeroService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class HeroControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private HeroService heroService;

    @Autowired
    private DungeonRepository dungeonRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private final String BASE_URL = "/hero/v1";

    private Long validDungeonId;

    private void setupDungeon() {
        Dungeon dungeon = new Dungeon();
        dungeon.setName("Controller Test Dungeon");
        dungeon.setDifficulty("EASY");
        Dungeon savedDungeon = dungeonRepository.save(dungeon);
        validDungeonId = savedDungeon.getId();
    }

    @BeforeEach
    void setUp() {
        if (validDungeonId == null) {
            setupDungeon();
        }
    }

    private HeroDto createAndSaveHero(String name) {
        HeroDto heroDto = new HeroDto(null, name, 30, validDungeonId);
        return heroService.addHero(heroDto);
    }

    @Test
    void getAllTest() throws Exception {
        createAndSaveHero("ControllerTestHero1");

        mockMvc.perform(get(BASE_URL + "/all")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").isNotEmpty());
    }

    @Test
    void getByIdTest() throws Exception {
        HeroDto savedHero = createAndSaveHero("ControllerTestHero2");

        mockMvc.perform(get(BASE_URL + "/" + savedHero.getId())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(savedHero.getId()))
                .andExpect(jsonPath("$.name").value("ControllerTestHero2"));
    }

    @Test
    void addHeroTest() throws Exception {
        HeroDto requestDto = new HeroDto(null, "NewControllerHero", 50, validDungeonId);

        mockMvc.perform(post(BASE_URL + "/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("NewControllerHero"))
                .andExpect(jsonPath("$.dungeonId").value(validDungeonId));

        List<HeroDto> heroes = heroService.getAll();
        Assertions.assertTrue(heroes.stream().anyMatch(h -> "NewControllerHero".equals(h.getName())));
    }

    @Test
    void updateHeroTest() throws Exception {
        HeroDto savedHero = createAndSaveHero("OldNameForUpdate");
        Long heroId = savedHero.getId();

        HeroDto updatedData = new HeroDto(heroId, "UpdatedControllerName", 77, validDungeonId);

        mockMvc.perform(put(BASE_URL + "/update/" + heroId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedData)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(heroId))
                .andExpect(jsonPath("$.name").value("UpdatedControllerName"))
                .andExpect(jsonPath("$.level").value(77));

        Assertions.assertEquals("UpdatedControllerName", heroService.getById(heroId).getName());
    }

    @Test
    void deleteHeroTest() throws Exception {
        HeroDto savedHero = createAndSaveHero("HeroToDelete");
        Long heroId = savedHero.getId();

        mockMvc.perform(delete(BASE_URL + "/delete/" + heroId)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());

        Assertions.assertThrows(java.util.NoSuchElementException.class,
                () -> heroService.getById(heroId));
    }
}