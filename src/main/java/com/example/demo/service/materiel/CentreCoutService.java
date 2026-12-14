package com.example.demo.service.materiel;

import com.example.demo.entity.materiel.CentreCout;
import com.example.demo.repository.materiel.CentreCoutRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CentreCoutService {
	private final CentreCoutRepository repository;
	public CentreCoutService(CentreCoutRepository repository) { this.repository = repository; }
	public List<CentreCout> listerTous() { return repository.findAll(); }
}
