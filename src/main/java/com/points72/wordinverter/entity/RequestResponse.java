package com.points72.wordinverter.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "request_response")
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestResponse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "original_sentence", nullable = false, length = 1000)
    private String originalSentence;

    @Column(name = "inverted_sentence", nullable = false, length = 1000)
    private String invertedSentence;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}
