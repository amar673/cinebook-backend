
package com.cinebook.repository;

import com.cinebook.entity.ShowSeat;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ShowSeatRepository extends JpaRepository<ShowSeat, Long> {

    List<ShowSeat> findByShowId(Long showId);

    boolean existsByShowIdAndSeatId(Long showId, Long seatId);

    // Delete generated seats belonging to a show.
    void deleteByShowId(Long showId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
           SELECT ss FROM ShowSeat ss
           WHERE ss.id IN :ids
           ORDER BY ss.id
           """)
    List<ShowSeat> findAllByIdsForUpdate(
            @Param("ids") List<Long> ids
    );
}
