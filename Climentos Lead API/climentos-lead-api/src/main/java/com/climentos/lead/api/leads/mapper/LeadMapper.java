package com.climentos.lead.api.leads.mapper;

import org.springframework.stereotype.Component;

import com.climentos.lead.api.leads.dto.LeadRequest;
import com.climentos.lead.api.leads.entity.Lead;

@Component
public class LeadMapper {

    public Lead toEntity(LeadRequest request) {

        Lead lead = new Lead();

        lead.setFullName(request.getFullName());
        lead.setCompanyName(request.getCompanyName());
        lead.setEmail(request.getEmail());
        lead.setPhone(request.getPhone());
        lead.setCountry(request.getCountry());
        lead.setBudget(request.getBudget());
        lead.setServiceRequired(request.getServiceRequired());
        lead.setSubject(request.getSubject());
        lead.setMessage(request.getMessage());

        return lead;
    }

}