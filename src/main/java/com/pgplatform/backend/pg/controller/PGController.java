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


}