
package com.cinebook.repository;

import com.cinebook.entity.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShowSeatRepository
        extends JpaRepository<ShowSeat, Long> {

    List<ShowSeat> findByShowId(Long showId);

    boolean existsByShowIdAndSeatId(
            Long showId,
            Long seatId
    );
}
