package com.climentos.lead.api.leads.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.climentos.lead.api.common.util.ReferenceNumberGenerator;
import com.climentos.lead.api.email.EmailService;
import com.climentos.lead.api.leads.dto.LeadRequest;
import com.climentos.lead.api.leads.dto.LeadResponse;
import com.climentos.lead.api.leads.entity.Lead;
import com.climentos.lead.api.leads.enums.LeadSource;
import com.climentos.lead.api.leads.mapper.LeadMapper;
import com.climentos.lead.api.leads.repository.LeadRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class LeadServiceImpl implements LeadService {

    private final LeadRepository leadRepository;
    private final LeadMapper leadMapper;
    private final ReferenceNumberGenerator referenceNumberGenerator;
    private final EmailService emailService;
    private static final Logger logger =
            LoggerFactory.getLogger(LeadServiceImpl.class);

    @Override
    public LeadResponse createLead(LeadRequest request) {

       logger.info("Creating lead for email: {}", request.getEmail());

       String referenceNo = referenceNumberGenerator.generate();

       logger.info("Generated Reference Number: {}", referenceNo);

       Lead lead = leadMapper.toEntity(request);
       lead.setReferenceNo(referenceNo);
       lead.setSource(LeadSource.WEBSITE);

       leadRepository.save(lead);
       logger.info("Lead {} saved successfully.",lead.getReferenceNo());

      try {
            emailService.sendCustomerAcknowledgement(lead);
            logger.info("Customer acknowledgement email sent.");

            emailService.sendAdminNotification(lead);
            logger.info("Admin notification email sent.");


          } catch (Exception ex) {
             logger.error("Unable to send acknowledgement email to {}", lead.getEmail(), ex);
          }

       logger.info("Returning success response for {}",lead.getReferenceNo());
       return LeadResponse.builder()
                .referenceNo(referenceNo)
                .build();

    }

}