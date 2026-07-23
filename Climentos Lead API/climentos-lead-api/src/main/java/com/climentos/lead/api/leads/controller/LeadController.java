package com.climentos.lead.api.leads.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.climentos.lead.api.common.constants.ApiConstants;
import com.climentos.lead.api.common.response.ApiResponse;
import com.climentos.lead.api.leads.dto.LeadRequest;
import com.climentos.lead.api.leads.dto.LeadResponse;
import com.climentos.lead.api.leads.service.LeadService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(ApiConstants.API_V1 + "/leads")
@RequiredArgsConstructor
@Validated
public class LeadController {

    private final LeadService leadService;

    @PostMapping
    public ResponseEntity<ApiResponse<LeadResponse>> createLead(
            @Valid @RequestBody LeadRequest request) {

        LeadResponse response = leadService.createLead(request);

        ApiResponse<LeadResponse> apiResponse =
                ApiResponse.<LeadResponse>builder()
                        .success(true)
                        .message("Thank you for contacting Climentos. Your enquiry has been submitted successfully.")
                        .data(response)
                        .build();

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(apiResponse);
    }

}