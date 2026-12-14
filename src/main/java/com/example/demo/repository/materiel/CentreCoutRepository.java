package com.example.demo.repository.materiel;

import com.example.demo.entity.materiel.CentreCout;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CentreCoutRepository extends JpaRepository<CentreCout, Integer> {
	Optional<CentreCout> findByCode(String code);
}
