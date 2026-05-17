package com.points72.wordinverter.controller;

import com.points72.wordinverter.dto.InvertRequest;
import com.points72.wordinverter.dto.RequestResponseDto;
import com.points72.wordinverter.service.WordInverterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@Tag(name = "Word Inverter", description = "Invert words in a sentence and query history")
public class WordInverterController {

    private final WordInverterService service;

    @PostMapping("/invert")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Invert words", description = "Reverses each word in the sentence character-by-character. Stores the request/response pair.")
    public RequestResponseDto invert(@Valid @RequestBody InvertRequest request) {
        return service.invert(request);
    }

    @GetMapping("/history")
    @Operation(summary = "Full history", description = "Returns all stored request/response pairs, newest first.")
    public List<RequestResponseDto> getHistory() {
        return service.getHistory();
    }

    @GetMapping("/search")
    @Operation(summary = "Search by word", description = "Returns all records whose original or inverted sentence contains the given word (case-insensitive).")
    public List<RequestResponseDto> search(
            @Parameter(description = "Word to search for", example = "abc")
            @RequestParam("word") String word) {
        if (word.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "word must not be blank");
        }
        return service.searchByWord(word);
    }
}
