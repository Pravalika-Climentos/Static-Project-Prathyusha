package com.climentos.lead.api.leads.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "lead_sequence")
public class LeadSequence {

    @Id
    private LocalDate sequenceDate;

    @Column(nullable = false)
    private Integer lastNumber;

}
