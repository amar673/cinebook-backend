
package com.cinebook.service;

import com.cinebook.dto.TheatreRequest;
import com.cinebook.dto.TheatreResponse;
import com.cinebook.entity.City;
import com.cinebook.entity.Theatre;
import com.cinebook.repository.CityRepository;
import com.cinebook.repository.TheatreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cinebook.exception.ResourceNotFoundException;
import java.util.List;

@Service
public class TheatreService {

    private final TheatreRepository theatreRepository;
    private final CityRepository cityRepository;

    public TheatreService(
            TheatreRepository theatreRepository,
            CityRepository cityRepository) {

        this.theatreRepository = theatreRepository;
        this.cityRepository = cityRepository;
    }

    @Transactional
    public TheatreResponse createTheatre(TheatreRequest request) {

        City city = cityRepository.findById(request.getCityId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "City not found with id: " + request.getCityId()));

        Theatre theatre = new Theatre();

        theatre.setName(request.getName());
        theatre.setAddress(request.getAddress());
        theatre.setTotalScreens(request.getTotalScreens());
        theatre.setFacilities(request.getFacilities());
        theatre.setCity(city);

        Theatre savedTheatre = theatreRepository.save(theatre);

        return mapToResponse(savedTheatre);
    }

    @Transactional(readOnly = true)
    public List<TheatreResponse> getAllTheatres() {

        return theatreRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public TheatreResponse getTheatreById(Long id) {

        Theatre theatre = theatreRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Theatre not found with id: " + id));

        return mapToResponse(theatre);
    }

    @Transactional(readOnly = true)
    public List<TheatreResponse> getTheatresByCity(Long cityId) {

        if (!cityRepository.existsById(cityId)) {
            throw new ResourceNotFoundException("City not found with id: " + cityId);
        }

        return theatreRepository.findByCityId(cityId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private TheatreResponse mapToResponse(Theatre theatre) {

        return new TheatreResponse(
                theatre.getId(),
                theatre.getName(),
                theatre.getAddress(),
                theatre.getTotalScreens(),
                theatre.getFacilities(),
                theatre.getCity().getId(),
                theatre.getCity().getName()
        );
    }
}
