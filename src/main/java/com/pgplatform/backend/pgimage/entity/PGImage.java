package com.pgplatform.backend.pgimage.entity;

import com.pgplatform.backend.pg.entity.PG;

import jakarta.persistence.*;

@Entity
@Table(name = "pg_images")
public class PGImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "pg_id")
    private PG pg;

    public PGImage() {
    }

    public Long getId() {
        return id;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public PG getPg() {
        return pg;
    }

    public void setPg(PG pg) {
        this.pg = pg;
    }
}