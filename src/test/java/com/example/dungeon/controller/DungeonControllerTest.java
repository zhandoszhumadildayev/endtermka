package com.example.dungeon.controller;

import com.example.dungeon.dto.DungeonDto;
import com.example.dungeon.service.DungeonService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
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
public class DungeonControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private DungeonService dungeonService;

    @Autowired
    private ObjectMapper objectMapper;

    private final String BASE_URL = "/dungeon/v1";

    private DungeonDto createAndSaveDungeon(String name) {
        DungeonDto dungeonDto = new DungeonDto(null, name, "EASY");
        return dungeonService.addDungeon(dungeonDto);
    }

    @Test
    void getAllTest() throws Exception {
        createAndSaveDungeon("Controller Dungeon 1");

        mockMvc.perform(get(BASE_URL + "/all")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").isNotEmpty());
    }

    @Test
    void getByIdTest() throws Exception {
        DungeonDto savedDungeon = createAndSaveDungeon("Controller Dungeon 2");

        mockMvc.perform(get(BASE_URL + "/" + savedDungeon.getId())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(savedDungeon.getId()))
                .andExpect(jsonPath("$.name").value("Controller Dungeon 2"));
    }

    @Test
    void addDungeonTest() throws Exception {
        DungeonDto requestDto = new DungeonDto(null, "New Controller Dungeon", "MEDIUM");

        mockMvc.perform(post(BASE_URL + "/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("New Controller Dungeon"));

        List<DungeonDto> dungeons = dungeonService.getAll();
        Assertions.assertTrue(dungeons.stream().anyMatch(d -> "New Controller Dungeon".equals(d.getName())));
    }

    @Test
    void updateDungeonTest() throws Exception {
        DungeonDto savedDungeon = createAndSaveDungeon("Old Name");
        Long dungeonId = savedDungeon.getId();

        DungeonDto updatedData = new DungeonDto(dungeonId, "Updated Controller Name", "HARD");

        mockMvc.perform(put(BASE_URL + "/update/" + dungeonId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedData)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(dungeonId))
                .andExpect(jsonPath("$.name").value("Updated Controller Name"));

        Assertions.assertEquals("Updated Controller Name", dungeonService.getById(dungeonId).getName());
    }

    @Test
    void deleteDungeonTest() throws Exception {
        DungeonDto savedDungeon = createAndSaveDungeon("Dungeon To Delete");
        Long dungeonId = savedDungeon.getId();

        mockMvc.perform(delete(BASE_URL + "/delete/" + dungeonId)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());

        Assertions.assertThrows(java.util.NoSuchElementException.class,
                () -> dungeonService.getById(dungeonId));
    }

    @Test
    void getAllEntitiesTest() throws Exception {
        mockMvc.perform(get(BASE_URL + "/entities")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.heroes").isArray())
                .andExpect(jsonPath("$.monsters").isArray());
    }
}