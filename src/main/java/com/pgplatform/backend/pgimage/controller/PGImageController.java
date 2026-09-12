package com.pgplatform.backend.pgimage.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.pgplatform.backend.pgimage.dto.PGImageResponse;
import com.pgplatform.backend.pgimage.service.PGImageService;

@RestController
public class PGImageController {

    @Autowired
    private PGImageService pgImageService;

    // Owner Upload Image
    @PostMapping("/api/owner/pg-image/upload/{pgId}")
    public String uploadImage(
            @PathVariable Long pgId,
            @RequestParam("file") MultipartFile file,
            Authentication authentication
    ) throws IOException {

        return pgImageService.uploadImage(
                pgId,
                file,
                authentication
        );
    }

    // Customer View PG Images
    @GetMapping("/api/customer/pg-image/{pgId}")
    public List<PGImageResponse> getPGImages(
            @PathVariable Long pgId
    ) {

        return pgImageService.getPGImages(pgId);

    }
}