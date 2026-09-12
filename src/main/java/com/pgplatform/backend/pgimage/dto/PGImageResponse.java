package com.pgplatform.backend.pgimage.dto;

public class PGImageResponse {

    private Long id;
    private String imageUrl;

    public PGImageResponse() {
    }

    public PGImageResponse(Long id, String imageUrl) {
        this.id = id;
        this.imageUrl = imageUrl;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
