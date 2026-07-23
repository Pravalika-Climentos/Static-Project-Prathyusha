package com.climentos.lead.api.common.util;

import java.time.LocalDate;
import java.time.Year;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.climentos.lead.api.leads.entity.LeadSequence;
import com.climentos.lead.api.leads.repository.LeadSequenceRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ReferenceNumberGenerator {

    private final LeadSequenceRepository repository;

    @Transactional
    public synchronized String generate() {

        LocalDate today = LocalDate.now();

        LeadSequence sequence = repository.findById(today)
                .orElseGet(() -> {
                    LeadSequence s = new LeadSequence();
                    s.setSequenceDate(today);
                    s.setLastNumber(0);
                    return s;
                });

        sequence.setLastNumber(sequence.getLastNumber() + 1);

        repository.save(sequence);

        return String.format(
                "CLM-LD-%s-%06d",
                today.format(DateTimeFormatter.BASIC_ISO_DATE),
                sequence.getLastNumber()
        );
    }
}