package com.pgplatform.backend.pgimage.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pgplatform.backend.pg.entity.PG;
import com.pgplatform.backend.pgimage.entity.PGImage;

public interface PGImageRepository extends JpaRepository<PGImage, Long> {

    List<PGImage> findByPg(PG pg);

}