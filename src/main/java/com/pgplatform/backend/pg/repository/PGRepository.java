package com.pgplatform.backend.pg.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.pg.entity.PG;


public interface PGRepository 
        extends JpaRepository<PG, Long>{
	List<PG> findByOwner(User owner);
	Optional<PG> findByIdAndOwner(Long id, User owner);
	List<PG> findByCityIgnoreCaseAndActiveTrue(String city);
	List<PG> findByMonthlyRentBetweenAndActiveTrue(
	        Double minRent,
	        Double maxRent
	);
	List<PG> findByAvailableBedsGreaterThanAndActiveTrue(
	        Integer availableBeds
	);
	@Query("""
			SELECT p FROM PG p
			WHERE p.active = true
			AND (:city IS NULL OR LOWER(p.city) = LOWER(:city))
			AND (:minRent IS NULL OR p.monthlyRent >= :minRent)
			AND (:maxRent IS NULL OR p.monthlyRent <= :maxRent)
			AND (:availableBeds IS NULL OR p.availableBeds >= :availableBeds)
			""")
			List<PG> searchPGs(
			        @Param("city") String city,
			        @Param("minRent") Double minRent,
			        @Param("maxRent") Double maxRent,
			        @Param("availableBeds") Integer availableBeds
			);
}