package com.pgplatform.backend.pg.service;
import java.util.List;
import java.util.ArrayList;
import org.springframework.security.core.Authentication;
import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.pg.dto.PGResponse;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pgplatform.backend.pg.dto.PGRequest;
import com.pgplatform.backend.pg.entity.PG;
import com.pgplatform.backend.pg.repository.PGRepository;
import com.pgplatform.backend.auth.repository.UserRepository;



@Service
public class PGService {


    @Autowired
    private PGRepository pgRepository;
    
    @Autowired
    private UserRepository userRepository;



    public String createPG(PGRequest request, Authentication authentication) {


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
        
        
        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow();


        pg.setOwner(owner);
        pgRepository.save(pg);



        return "PG created successfully";

    }
    public List<PGResponse> getMyPGs(Authentication authentication) {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow();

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
                            pg.getAvailableBeds()

                    )

            );

        }

        return response;

    }
    public String updatePG(
            Long pgId,
            PGRequest request,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow();

        PG pg = pgRepository
                .findByIdAndOwner(pgId, owner)
                .orElseThrow(() ->
                        new RuntimeException("PG not found or you are not the owner")
                );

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
    public String deletePG(
            Long pgId,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow();

        PG pg = pgRepository
                .findByIdAndOwner(pgId, owner)
                .orElseThrow(() ->
                        new RuntimeException("PG not found or you are not the owner")
                );

        pgRepository.delete(pg);

        return "PG deleted successfully";
    }

}