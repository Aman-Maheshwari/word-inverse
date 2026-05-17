package com.points72.wordinverter.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@Schema(description = "Request body containing the sentence whose words will be inverted")
public class InvertRequest {

    @NotBlank(message = "Sentence must not be blank")
    @Schema(description = "Input sentence", example = "abc def ghi")
    private String sentence;
}
