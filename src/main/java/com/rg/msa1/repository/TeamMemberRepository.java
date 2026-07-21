package com.rg.msa1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rg.msa1.model.TeamMember;

public interface TeamMemberRepository extends JpaRepository<TeamMember, Long> {
	TeamMember findByUserId(Long userId);
}
