package com.climentos.lead.api.email;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.*;

@Configuration
@ConfigurationProperties(prefix = "application.email")
@Getter
@Setter
public class EmailProperties {

    private String from;

    private String admin;

    private String companyName;

}
