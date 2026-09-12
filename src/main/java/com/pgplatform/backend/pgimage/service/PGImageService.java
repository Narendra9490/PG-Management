package com.pgplatform.backend.pgimage.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.auth.repository.UserRepository;
import com.pgplatform.backend.exception.ResourceNotFoundException;
import com.pgplatform.backend.pg.entity.PG;
import com.pgplatform.backend.pg.repository.PGRepository;
import com.pgplatform.backend.pgimage.dto.PGImageResponse;
import com.pgplatform.backend.pgimage.entity.PGImage;
import com.pgplatform.backend.pgimage.repository.PGImageRepository;

@Service
public class PGImageService {

    @Autowired
    private Cloudinary cloudinary;

    @Autowired
    private PGRepository pgRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PGImageRepository pgImageRepository;
    public String uploadImage(
            Long pgId,
            MultipartFile file,
            Authentication authentication
    ) throws IOException {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Owner not found"));

        PG pg = pgRepository
                .findByIdAndOwner(pgId, owner)
                .orElseThrow(() ->
                        new ResourceNotFoundException("PG not found"));

        Map uploadResult = cloudinary.uploader().upload(
                file.getBytes(),
                Map.of()
        );

        String imageUrl = uploadResult.get("secure_url").toString();

        PGImage image = new PGImage();

        image.setPg(pg);
        image.setImageUrl(imageUrl);

        pgImageRepository.save(image);

        return "Image uploaded successfully";
    }
    public List<PGImageResponse> getPGImages(Long pgId) {

        PG pg = pgRepository
                .findById(pgId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("PG not found"));

        List<PGImage> images = pgImageRepository.findByPg(pg);

        List<PGImageResponse> response = new ArrayList<>();

        for (PGImage image : images) {

            response.add(

                    new PGImageResponse(
                            image.getId(),
                            image.getImageUrl()
                    )

            );

        }

        return response;
    }

}