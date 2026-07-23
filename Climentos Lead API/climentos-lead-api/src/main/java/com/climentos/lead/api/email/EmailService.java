package com.climentos.lead.api.email;

import com.climentos.lead.api.leads.entity.Lead;

public interface EmailService {

    void sendCustomerAcknowledgement(Lead lead);

    void sendAdminNotification(Lead lead);

}