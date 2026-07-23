package com.climentos.lead.api.leads.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;

import com.climentos.lead.api.leads.entity.LeadSequence;

public interface LeadSequenceRepository extends JpaRepository<LeadSequence, LocalDate> {
}
