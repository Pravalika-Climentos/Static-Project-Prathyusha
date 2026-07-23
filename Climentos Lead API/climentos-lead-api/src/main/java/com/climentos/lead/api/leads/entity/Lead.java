package com.climentos.lead.api.leads.entity;

import java.time.LocalDateTime;

import com.climentos.lead.api.leads.enums.LeadSource;
import com.climentos.lead.api.leads.enums.LeadStatus;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "leads")
public class Lead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "reference_no", unique = true, nullable = false, length = 30)
    private String referenceNo;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @Column(name = "company_name", length = 150)
    private String companyName;

    @Column(nullable = false, length = 120)
    private String email;

    @Column(length = 20)
    private String phone;

    @Column(length = 80)
    private String country;

    @Column(name = "service_required", length = 100)
    private String serviceRequired;

    @Column(length = 200)
    private String subject;

    @Column(name = "budget")
    private String budget;

    @Lob
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LeadStatus status;

    @Enumerated(EnumType.STRING)
    private LeadSource source;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
    createdAt = LocalDateTime.now();
    updatedAt = LocalDateTime.now();
    status = LeadStatus.NEW;
    }

    @PreUpdate
    public void onUpdate() {
    updatedAt = LocalDateTime.now();
}

}