package com.points72.wordinverter.repository;

import com.points72.wordinverter.entity.RequestResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RequestResponseRepository extends JpaRepository<RequestResponse, Long> {

    List<RequestResponse> findAllByOrderByCreatedAtDesc();

    @Query("""
            SELECT r FROM RequestResponse r
            WHERE LOWER(r.originalSentence) LIKE LOWER(CONCAT('%', :word, '%'))
               OR LOWER(r.invertedSentence) LIKE LOWER(CONCAT('%', :word, '%'))
            ORDER BY r.createdAt DESC
            """)
    List<RequestResponse> findByWord(@Param("word") String word);
}
