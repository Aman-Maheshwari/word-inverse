package com.points72.wordinverter.service;

import com.points72.wordinverter.dto.InvertRequest;
import com.points72.wordinverter.dto.RequestResponseDto;
import com.points72.wordinverter.entity.RequestResponse;
import com.points72.wordinverter.repository.RequestResponseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WordInverterServiceTest {

    @Mock
    private RequestResponseRepository repository;

    @InjectMocks
    private WordInverterServiceImpl service;

    private RequestResponse savedEntity;

    @BeforeEach
    void setUp() {
        savedEntity = RequestResponse.builder()
                .id(1L)
                .originalSentence("abc def")
                .invertedSentence("cba fed")
                .createdAt(LocalDateTime.now())
                .build();
    }

    // --- invertWords unit tests (pure logic, no Spring context) ---

    @Test
    void invertWords_singleWord() {
        assertThat(service.invertWords("hello")).isEqualTo("olleh");
    }

    @Test
    void invertWords_multiplWords() {
        assertThat(service.invertWords("abc def ghi")).isEqualTo("cba fed ihg");
    }

    @Test
    void invertWords_emptyString() {
        assertThat(service.invertWords("")).isEqualTo("");
    }

    @Test
    void invertWords_preservesWordOrder() {
        assertThat(service.invertWords("one two three")).isEqualTo("eno owt eerht");
    }

    @Test
    void invertWords_singleCharWords() {
        assertThat(service.invertWords("a b c")).isEqualTo("a b c");
    }

    // --- invert() orchestration tests ---

    @Test
    void invert_savesAndReturnsDto() {
        when(repository.save(any())).thenReturn(savedEntity);

        InvertRequest request = mock(InvertRequest.class);
        when(request.getSentence()).thenReturn("abc def");

        RequestResponseDto result = service.invert(request);

        assertThat(result.getOriginalSentence()).isEqualTo("abc def");
        assertThat(result.getInvertedSentence()).isEqualTo("cba fed");
        assertThat(result.getId()).isEqualTo(1L);
        verify(repository).save(any(RequestResponse.class));
    }

    // --- getHistory() tests ---

    @Test
    void getHistory_returnsAllRecords() {
        when(repository.findAllByOrderByCreatedAtDesc()).thenReturn(List.of(savedEntity));

        List<RequestResponseDto> history = service.getHistory();

        assertThat(history).hasSize(1);
        assertThat(history.get(0).getOriginalSentence()).isEqualTo("abc def");
    }

    @Test
    void getHistory_emptyWhenNoRecords() {
        when(repository.findAllByOrderByCreatedAtDesc()).thenReturn(List.of());
        assertThat(service.getHistory()).isEmpty();
    }

    // --- searchByWord() tests ---

    @Test
    void searchByWord_returnsMatchingRecords() {
        when(repository.findByWord("abc")).thenReturn(List.of(savedEntity));

        List<RequestResponseDto> results = service.searchByWord("abc");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getOriginalSentence()).isEqualTo("abc def");
    }

    @Test
    void searchByWord_trimsInputBeforeQuerying() {
        when(repository.findByWord("abc")).thenReturn(List.of(savedEntity));

        List<RequestResponseDto> results = service.searchByWord("  abc  ");

        verify(repository).findByWord("abc");
        assertThat(results).hasSize(1);
    }
}
