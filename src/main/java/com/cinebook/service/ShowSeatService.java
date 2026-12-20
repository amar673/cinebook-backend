
package com.cinebook.service;

import com.cinebook.dto.ShowSeatResponse;
import com.cinebook.entity.*;
import com.cinebook.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cinebook.exception.ResourceNotFoundException;

import java.util.List;

@Service
public class ShowSeatService {

    private final ShowSeatRepository showSeatRepository;
    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;

    public ShowSeatService(
            ShowSeatRepository showSeatRepository,
            ShowRepository showRepository,
            SeatRepository seatRepository) {

        this.showSeatRepository = showSeatRepository;
        this.showRepository = showRepository;
        this.seatRepository = seatRepository;
    }

    @Transactional
    public List<ShowSeatResponse> generateShowSeats(Long showId) {

        Show show = showRepository.findById(showId)
                .orElseThrow(() ->
                        new  ResourceNotFoundException(
                                "Show not found with id: " + showId));

        Long screenId = show.getScreen().getId();

        List<Seat> seats = seatRepository.findByScreenId(screenId);

        if (seats.isEmpty()) {
            throw new RuntimeException(
                    "No seats found for screen id: " + screenId);
        }

        for (Seat seat : seats) {

            boolean alreadyExists =
                    showSeatRepository.existsByShowIdAndSeatId(
                            showId,
                            seat.getId()
                    );

            if (!alreadyExists) {

                ShowSeat showSeat = new ShowSeat();

                showSeat.setShow(show);
                showSeat.setSeat(seat);
                showSeat.setStatus(SeatStatus.AVAILABLE);
                showSeat.setPrice(seat.getPrice());

                showSeatRepository.save(showSeat);
            }
        }

        return getShowSeats(showId);
    }

    @Transactional(readOnly = true)
    public List<ShowSeatResponse> getShowSeats(Long showId) {

        if (!showRepository.existsById(showId)) {
            throw new ResourceNotFoundException(
                    "Show not found with id: " + showId);
        }

        return showSeatRepository.findByShowId(showId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private ShowSeatResponse mapToResponse(ShowSeat showSeat) {

        Seat seat = showSeat.getSeat();

        return new ShowSeatResponse(
                showSeat.getId(),
                showSeat.getShow().getId(),
                seat.getId(),
                seat.getSeatNumber(),
                seat.getSeatRow(),
                seat.getSeatType(),
                showSeat.getStatus().name(),
                showSeat.getPrice()
        );
    }
}
