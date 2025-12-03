package com.example.dungeon.controller;

import com.example.dungeon.dto.MonsterDto;
import com.example.dungeon.entity.Dungeon;
import com.example.dungeon.repository.DungeonRepository; // ИМПОРТ
import com.example.dungeon.service.MonsterService;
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
public class MonsterControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private MonsterService monsterService;

    @Autowired
    private DungeonRepository dungeonRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private final String BASE_URL = "/monster/v1";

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

    private MonsterDto createAndSaveMonster(String name) {
        MonsterDto monsterDto = new MonsterDto(null, name, 30, validDungeonId);
        return monsterService.addMonster(monsterDto);
    }

    @Test
    void getAllTest() throws Exception {
        createAndSaveMonster("Controller Monster 1");

        mockMvc.perform(get(BASE_URL + "/all")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").isNotEmpty());
    }

    @Test
    void getByIdTest() throws Exception {
        MonsterDto savedMonster = createAndSaveMonster("Controller Monster 2");

        mockMvc.perform(get(BASE_URL + "/" + savedMonster.getId())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(savedMonster.getId()))
                .andExpect(jsonPath("$.name").value("Controller Monster 2"));
    }

    @Test
    void addMonsterTest() throws Exception {
        MonsterDto requestDto = new MonsterDto(null, "New Controller Monster", 50, validDungeonId);

        mockMvc.perform(post(BASE_URL + "/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("New Controller Monster"))
                .andExpect(jsonPath("$.dungeonId").value(validDungeonId));

        List<MonsterDto> monsters = monsterService.getAll();
        Assertions.assertTrue(monsters.stream().anyMatch(m -> "New Controller Monster".equals(m.getName())));
    }

    @Test
    void updateMonsterTest() throws Exception {
        MonsterDto savedMonster = createAndSaveMonster("Old Name Monster");
        Long monsterId = savedMonster.getId();
        MonsterDto updatedData = new MonsterDto(monsterId, "Updated Controller Name", 77, validDungeonId);

        mockMvc.perform(put(BASE_URL + "/update/" + monsterId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedData)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(monsterId))
                .andExpect(jsonPath("$.name").value("Updated Controller Name"));

        Assertions.assertEquals("Updated Controller Name", monsterService.getById(monsterId).getName());

    }

    @Test
    void deleteMonsterTest() throws Exception {
        MonsterDto savedMonster = createAndSaveMonster("Monster To Delete");
        Long monsterId = savedMonster.getId();

        mockMvc.perform(delete(BASE_URL + "/delete/" + monsterId)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());

        Assertions.assertThrows(java.util.NoSuchElementException.class,
                () -> monsterService.getById(monsterId));
    }
}