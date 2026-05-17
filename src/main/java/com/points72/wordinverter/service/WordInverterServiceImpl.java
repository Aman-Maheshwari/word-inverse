package com.points72.wordinverter.service;

import com.points72.wordinverter.dto.InvertRequest;
import com.points72.wordinverter.dto.RequestResponseDto;
import com.points72.wordinverter.entity.RequestResponse;
import com.points72.wordinverter.repository.RequestResponseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WordInverterServiceImpl implements WordInverterService {

    private final RequestResponseRepository repository;

    @Override
    @Transactional
    public RequestResponseDto invert(InvertRequest request) {
        String original = request.getSentence();
        String inverted = invertWords(original);

        RequestResponse saved = repository.save(
                RequestResponse.builder()
                        .originalSentence(original)
                        .invertedSentence(inverted)
                        .build()
        );

        return RequestResponseDto.from(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RequestResponseDto> getHistory() {
        return repository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(RequestResponseDto::from)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RequestResponseDto> searchByWord(String word) {
        return repository.findByWord(word.trim())
                .stream()
                .map(RequestResponseDto::from)
                .collect(Collectors.toList());
    }

    // Reverses each word character-by-character; preserves word order and spacing.
    // "abc def" -> "cba fed"
    String invertWords(String sentence) {
        return Arrays.stream(sentence.split(" ", -1))
                .map(word -> new StringBuilder(word).reverse().toString())
                .collect(Collectors.joining(" "));
    }
}
