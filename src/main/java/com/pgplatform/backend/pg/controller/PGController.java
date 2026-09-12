package com.pgplatform.backend.pg.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pgplatform.backend.pg.dto.PGRequest;
import com.pgplatform.backend.pg.dto.PGResponse;
import com.pgplatform.backend.pg.service.PGService;




@RestController
@RequestMapping("/api/owner/pg")
public class PGController {



    @Autowired
    private PGService pgService;



    @PostMapping("/create")
    public String createPG(
            @RequestBody PGRequest request,
            Authentication authentication
    ) {

        return pgService.createPG(
                request,
                authentication
        );
    }
    @GetMapping("/my-pgs")
    public List<PGResponse> getMyPGs(
            Authentication authentication
    ) {

        return pgService.getMyPGs(authentication);

    }
    @PutMapping("/update/{id}")
    public String updatePG(
            @PathVariable Long id,
            @RequestBody PGRequest request,
            Authentication authentication
    ) {

        return pgService.updatePG(
                id,
                request,
                authentication
        );

    }
    @DeleteMapping("/delete/{id}")
    public String deletePG(
            @PathVariable Long id,
            Authentication authentication
    ) {

        return pgService.deletePG(
                id,
                authentication
        );

    }
    @GetMapping("/customer/search")
    public List<PGResponse> searchPGByCity(
            @RequestParam String city
    ) {

        return pgService.searchByCity(city);

    }
    @GetMapping("/customer/search/rent")
    public List<PGResponse> searchByRent(
            @RequestParam Double minRent,
            @RequestParam Double maxRent
    ) {

        return pgService.searchByRent(
                minRent,
                maxRent
        );

    }
    @GetMapping("/customer/search/beds")
    public List<PGResponse> searchByAvailableBeds(
            @RequestParam Integer availableBeds
    ) {

        return pgService.searchByAvailableBeds(
                availableBeds
        );

    }
    @GetMapping("/customer/search/filter")
    public List<PGResponse> searchPGs(

            @RequestParam(required = false) String city,

            @RequestParam(required = false) Double minRent,

            @RequestParam(required = false) Double maxRent,

            @RequestParam(required = false) Integer availableBeds

    ) {

        return pgService.searchPGs(
                city,
                minRent,
                maxRent,
                availableBeds
        );

    }
    @GetMapping("/customer/all")
    public List<PGResponse> getAllPGs() {

        return pgService.getAllPGs();

    }
    @GetMapping("/customer/{id}")
    public PGResponse getPGById(
            @PathVariable Long id
    ) {

        return pgService.getPGById(id);

    }


}