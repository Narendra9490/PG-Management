package com.pgplatform.backend.pg.repository;
import java.util.List;
import com.pgplatform.backend.auth.entity.User;
import java.util.Optional;
import com.pgplatform.backend.auth.entity.User;




import org.springframework.data.jpa.repository.JpaRepository;

import com.pgplatform.backend.pg.entity.PG;


public interface PGRepository 
        extends JpaRepository<PG, Long>{
	List<PG> findByOwner(User owner);
	Optional<PG> findByIdAndOwner(Long id, User owner);

}