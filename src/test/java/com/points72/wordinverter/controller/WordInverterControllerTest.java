package com.points72.wordinverter.controller;

import com.points72.wordinverter.dto.RequestResponseDto;
import com.points72.wordinverter.service.WordInverterService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(WordInverterController.class)
class WordInverterControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private WordInverterService service;

    private RequestResponseDto sampleDto() {
        return RequestResponseDto.builder()
                .id(1L)
                .originalSentence("abc def")
                .invertedSentence("cba fed")
                .createdAt(LocalDateTime.of(2026, 5, 16, 12, 0))
                .build();
    }

    // --- POST /api/v1/invert ---

    @Test
    void invert_returns201WithResult() throws Exception {
        when(service.invert(any())).thenReturn(sampleDto());

        mockMvc.perform(post("/api/v1/invert")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"sentence\":\"abc def\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.originalSentence").value("abc def"))
                .andExpect(jsonPath("$.invertedSentence").value("cba fed"))
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void invert_returns400WhenSentenceIsBlank() throws Exception {
        mockMvc.perform(post("/api/v1/invert")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"sentence\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void invert_returns400WhenBodyIsMissing() throws Exception {
        mockMvc.perform(post("/api/v1/invert")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }

    // --- GET /api/v1/history ---

    @Test
    void getHistory_returns200WithList() throws Exception {
        when(service.getHistory()).thenReturn(List.of(sampleDto()));

        mockMvc.perform(get("/api/v1/history"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].invertedSentence").value("cba fed"));
    }

    @Test
    void getHistory_returnsEmptyArrayWhenNoRecords() throws Exception {
        when(service.getHistory()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/history"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    // --- GET /api/v1/search ---

    @Test
    void search_returns200WithMatchingResults() throws Exception {
        when(service.searchByWord("abc")).thenReturn(List.of(sampleDto()));

        mockMvc.perform(get("/api/v1/search").param("word", "abc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].originalSentence").value("abc def"));
    }

    @Test
    void search_returns400WhenWordIsBlank() throws Exception {
        mockMvc.perform(get("/api/v1/search").param("word", "   "))
                .andExpect(status().isBadRequest());
    }

    @Test
    void search_returns400WhenWordParamIsMissing() throws Exception {
        mockMvc.perform(get("/api/v1/search"))
                .andExpect(status().isBadRequest());
    }
}
