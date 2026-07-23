package com.climentos.lead.api.leads.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LeadRequest {

    @NotBlank(message = "Full name is required")
    @Size(max = 100)
    private String fullName;

    @Size(max = 150)
    private String companyName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email address")
    @Size(max = 120)
    private String email;

    @Pattern(
            regexp = "^[0-9+\\-() ]{7,20}$",
            message = "Invalid phone number"
    )
    private String phone;

    @Size(max = 80)
    private String country;

    @NotBlank(message = "Service is required")
    @Size(max = 100)
    private String serviceRequired;

    @NotBlank(message = "Subject is required")
    @Size(max = 200)
    private String subject;

    private String budget;

    @NotBlank(message = "Message is required")
    private String message;

}