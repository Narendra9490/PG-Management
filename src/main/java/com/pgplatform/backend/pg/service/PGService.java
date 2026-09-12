package com.pgplatform.backend.pg.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.auth.repository.UserRepository;
import com.pgplatform.backend.exception.ResourceNotFoundException;
import com.pgplatform.backend.pg.dto.PGRequest;
import com.pgplatform.backend.pg.dto.PGResponse;
import com.pgplatform.backend.pg.entity.PG;
import com.pgplatform.backend.pg.repository.PGRepository;

@Service
public class PGService {

    @Autowired
    private PGRepository pgRepository;

    @Autowired
    private UserRepository userRepository;

    // Create PG
    public String createPG(PGRequest request, Authentication authentication) {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Owner not found"));

        PG pg = new PG();

        pg.setName(request.getName());
        pg.setAddress(request.getAddress());
        pg.setCity(request.getCity());
        pg.setDescription(request.getDescription());
        pg.setMonthlyRent(request.getMonthlyRent());
        pg.setTotalRooms(request.getTotalRooms());
        pg.setAvailableBeds(request.getAvailableBeds());

        pg.setActive(true);
        pg.setCreatedAt(LocalDateTime.now());
        pg.setOwner(owner);

        pgRepository.save(pg);

        return "PG created successfully";
    }

    // Get Owner PGs
    public List<PGResponse> getMyPGs(Authentication authentication) {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Owner not found"));

        List<PG> pgList = pgRepository.findByOwner(owner);

        List<PGResponse> response = new ArrayList<>();

        for (PG pg : pgList) {

            response.add(
                    new PGResponse(
                            pg.getId(),
                            pg.getName(),
                            pg.getAddress(),
                            pg.getCity(),
                            pg.getDescription(),
                            pg.getMonthlyRent(),
                            pg.getTotalRooms(),
                            pg.getAvailableBeds(),
                            pg.isActive()
                    )
            );
        }

        return response;
    }

    // Update PG
    public String updatePG(
            Long pgId,
            PGRequest request,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Owner not found"));

        PG pg = pgRepository
                .findByIdAndOwner(pgId, owner)
                .orElseThrow(() ->
                        new ResourceNotFoundException("PG not found"));

        pg.setName(request.getName());
        pg.setAddress(request.getAddress());
        pg.setCity(request.getCity());
        pg.setDescription(request.getDescription());
        pg.setMonthlyRent(request.getMonthlyRent());
        pg.setTotalRooms(request.getTotalRooms());
        pg.setAvailableBeds(request.getAvailableBeds());

        pgRepository.save(pg);

        return "PG updated successfully";
    }

    // Delete PG
    public String deletePG(
            Long pgId,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Owner not found"));

        PG pg = pgRepository
                .findByIdAndOwner(pgId, owner)
                .orElseThrow(() ->
                        new ResourceNotFoundException("PG not found"));

        pgRepository.delete(pg);

        return "PG deleted successfully";
    }

    // Search PG by City
    public List<PGResponse> searchByCity(String city) {

        List<PG> pgList =pgRepository.findByCityIgnoreCaseAndActiveTrue(city);

        List<PGResponse> response = new ArrayList<>();

        for (PG pg : pgList) {

            response.add(
                    new PGResponse(
                            pg.getId(),
                            pg.getName(),
                            pg.getAddress(),
                            pg.getCity(),
                            pg.getDescription(),
                            pg.getMonthlyRent(),
                            pg.getTotalRooms(),
                            pg.getAvailableBeds(),
                            pg.isActive()
                    )
            );
        }

        return response;
    }
    public List<PGResponse> searchByRent(
            Double minRent,
            Double maxRent
    ) {

        List<PG> pgList =
                pgRepository.findByMonthlyRentBetweenAndActiveTrue(
                        minRent,
                        maxRent
                );

        List<PGResponse> response = new ArrayList<>();

        for (PG pg : pgList) {

            response.add(
                    new PGResponse(
                            pg.getId(),
                            pg.getName(),
                            pg.getAddress(),
                            pg.getCity(),
                            pg.getDescription(),
                            pg.getMonthlyRent(),
                            pg.getTotalRooms(),
                            pg.getAvailableBeds(),
                            pg.isActive()
                    )
            );

        }

        return response;
    }
    public List<PGResponse> searchByAvailableBeds(
            Integer availableBeds
    ) {

        List<PG> pgList =
                pgRepository.findByAvailableBedsGreaterThanAndActiveTrue(
                        availableBeds
                );

        List<PGResponse> response = new ArrayList<>();

        for (PG pg : pgList) {

            response.add(
                    new PGResponse(
                            pg.getId(),
                            pg.getName(),
                            pg.getAddress(),
                            pg.getCity(),
                            pg.getDescription(),
                            pg.getMonthlyRent(),
                            pg.getTotalRooms(),
                            pg.getAvailableBeds(),
                            pg.isActive()
                    )
            );

        }

        return response;

    }
    public List<PGResponse> searchPGs(
            String city,
            Double minRent,
            Double maxRent,
            Integer availableBeds
    ) {

        List<PG> pgList = pgRepository.searchPGs(
                city,
                minRent,
                maxRent,
                availableBeds
        );

        List<PGResponse> response = new ArrayList<>();

        for (PG pg : pgList) {

            response.add(
                    new PGResponse(
                            pg.getId(),
                            pg.getName(),
                            pg.getAddress(),
                            pg.getCity(),
                            pg.getDescription(),
                            pg.getMonthlyRent(),
                            pg.getTotalRooms(),
                            pg.getAvailableBeds(),
                            pg.isActive()
                    )
            );

        }

        return response;
    }
    public List<PGResponse> getAllPGs() {

        List<PG> pgList = pgRepository.findAll();

        List<PGResponse> response = new ArrayList<>();

        for (PG pg : pgList) {

            if (pg.isActive()) {

                response.add(

                    new PGResponse(

                        pg.getId(),

                        pg.getName(),

                        pg.getAddress(),

                        pg.getCity(),

                        pg.getDescription(),

                        pg.getMonthlyRent(),

                        pg.getTotalRooms(),

                        pg.getAvailableBeds(),

                        pg.isActive()

                    )

                );

            }

        }

        return response;

    }
    public PGResponse getPGById(Long id) {

        PG pg = pgRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException("PG not found"));

        return new PGResponse(

                pg.getId(),

                pg.getName(),

                pg.getAddress(),

                pg.getCity(),

                pg.getDescription(),

                pg.getMonthlyRent(),

                pg.getTotalRooms(),

                pg.getAvailableBeds(),

                pg.isActive()

        );

    }

}