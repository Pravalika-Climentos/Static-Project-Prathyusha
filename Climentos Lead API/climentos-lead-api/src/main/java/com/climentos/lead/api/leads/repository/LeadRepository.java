package com.climentos.lead.api.leads.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.climentos.lead.api.leads.entity.Lead;

public interface LeadRepository extends JpaRepository<Lead, Long> {

    Optional<Lead> findByReferenceNo(String referenceNo);

    Optional<Lead> findByEmail(String email);

}