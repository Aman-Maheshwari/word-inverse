package com.points72.wordinverter.dto;

import com.points72.wordinverter.entity.RequestResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
@Schema(description = "A stored request/response pair")
public class RequestResponseDto {

    @Schema(description = "Record ID", example = "1")
    private Long id;

    @Schema(description = "Original sentence sent by the client", example = "abc def")
    private String originalSentence;

    @Schema(description = "Inverted sentence returned to the client", example = "cba fed")
    private String invertedSentence;

    @Schema(description = "Timestamp of the request")
    private LocalDateTime createdAt;

    public static RequestResponseDto from(RequestResponse entity) {
        return RequestResponseDto.builder()
                .id(entity.getId())
                .originalSentence(entity.getOriginalSentence())
                .invertedSentence(entity.getInvertedSentence())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
