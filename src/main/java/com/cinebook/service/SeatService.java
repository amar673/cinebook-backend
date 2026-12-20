
package com.cinebook.service;

import com.cinebook.dto.SeatRequest;
import com.cinebook.dto.SeatResponse;
import com.cinebook.entity.Screen;
import com.cinebook.entity.Seat;
import com.cinebook.repository.ScreenRepository;
import com.cinebook.repository.SeatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cinebook.exception.ResourceNotFoundException;
import java.util.List;

@Service
public class SeatService {

    private final SeatRepository seatRepository;
    private final ScreenRepository screenRepository;

    public SeatService(
            SeatRepository seatRepository,
            ScreenRepository screenRepository) {

        this.seatRepository = seatRepository;
        this.screenRepository = screenRepository;
    }

    @Transactional
    public SeatResponse createSeat(SeatRequest request) {

        Screen screen = screenRepository.findById(request.getScreenId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Screen not found with id: " + request.getScreenId()));

        boolean seatExists =
                seatRepository.existsByScreenIdAndSeatNumber(
                        request.getScreenId(),
                        request.getSeatNumber()
                );

        if (seatExists) {
            throw new ResourceNotFoundException(
                    "Seat already exists with number: " + request.getSeatNumber());
        }

        Seat seat = new Seat();

        seat.setSeatNumber(request.getSeatNumber());
        seat.setSeatRow(request.getSeatRow());
        seat.setSeatType(request.getSeatType());
        seat.setPrice(request.getPrice());
        seat.setScreen(screen);

        Seat savedSeat = seatRepository.save(seat);

        return mapToResponse(savedSeat);
    }

    @Transactional(readOnly = true)
    public List<SeatResponse> getAllSeats() {

        return seatRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public SeatResponse getSeatById(Long id) {

        Seat seat = seatRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Seat not found with id: " + id));

        return mapToResponse(seat);
    }

    @Transactional(readOnly = true)
    public List<SeatResponse> getSeatsByScreen(Long screenId) {

        if (!screenRepository.existsById(screenId)) {
            throw new ResourceNotFoundException(
                    "Screen not found with id: " + screenId);
        }

        return seatRepository.findByScreenId(screenId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private SeatResponse mapToResponse(Seat seat) {

        return new SeatResponse(
                seat.getId(),
                seat.getSeatNumber(),
                seat.getSeatRow(),
                seat.getSeatType(),
                seat.getPrice(),
                seat.getScreen().getId(),
                seat.getScreen().getName()
        );
    }
}
