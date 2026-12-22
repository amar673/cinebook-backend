
package com.cinebook.repository;

import com.cinebook.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {

    List<Show> findByMovieId(Long movieId);

    List<Show> findByScreenId(Long screenId);

    List<Show> findByShowDate(LocalDate showDate);

    List<Show> findByMovieIdAndShowDate(
            Long movieId,
            LocalDate showDate
    );

    // Check whether another show overlaps with the requested time.
    @Query("""
           SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END
           FROM Show s
           WHERE s.screen.id = :screenId
           AND s.showDate = :showDate
           AND s.startTime < :endTime
           AND s.endTime > :startTime
           """)
    boolean existsOverlappingShow(
            @Param("screenId") Long screenId,
            @Param("showDate") LocalDate showDate,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime
    );

    // Check overlap while excluding the show being updated.
    @Query("""
           SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END
           FROM Show s
           WHERE s.screen.id = :screenId
           AND s.id <> :showId
           AND s.showDate = :showDate
           AND s.startTime < :endTime
           AND s.endTime > :startTime
           """)
    boolean existsOverlappingShowExcludingId(
            @Param("screenId") Long screenId,
            @Param("showDate") LocalDate showDate,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime,
            @Param("showId") Long showId
    );
}
