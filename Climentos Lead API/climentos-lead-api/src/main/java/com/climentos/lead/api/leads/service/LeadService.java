package com.climentos.lead.api.leads.service;

import com.climentos.lead.api.leads.dto.LeadRequest;
import com.climentos.lead.api.leads.dto.LeadResponse;

public interface LeadService {

    LeadResponse createLead(LeadRequest request);

}