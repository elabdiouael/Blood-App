package com.diagblood.api.repository;

import com.diagblood.api.entity.core.Hopital;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface HopitalRepository extends JpaRepository<Hopital, UUID> {
}