package com.rg.msa1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rg.msa1.model.Team;

public interface TeamRepository extends JpaRepository<Team, Long> {
	Team findByName(String name);
}
