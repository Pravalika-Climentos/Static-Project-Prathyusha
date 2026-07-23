package com.climentos.lead.api.email;

import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.climentos.lead.api.leads.entity.Lead;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;
    
    private final EmailProperties emailProperties;

      private static final Logger logger =
            LoggerFactory.getLogger(EmailServiceImpl.class);
   @Override
public void sendCustomerAcknowledgement(Lead lead) {

    try {

        MimeMessage mimeMessage = mailSender.createMimeMessage();

        MimeMessageHelper helper =
                new MimeMessageHelper(mimeMessage, true, "UTF-8");

        helper.setFrom(emailProperties.getFrom());

        helper.setTo(lead.getEmail());

        helper.setSubject("Thank you for contacting Climentos");

        helper.setText(buildCustomerEmail(lead), true);

        mailSender.send(mimeMessage);

    } catch (Exception ex) {

        logger.error("Unable to send acknowledgement email", ex);

    }

}

   private String buildCustomerEmail(Lead lead) {

    return """
        <html>

        <body style="font-family:Arial;background:#f5f7fa;padding:30px;">

            <table width="650"
                   align="center"
                   style="background:white;
                          border-radius:10px;
                          overflow:hidden;
                          box-shadow:0 2px 10px rgba(0,0,0,.08);">

                <tr>

                    <td style="
                        background:#0F4C81;
                        color:white;
                        padding:25px;
                        text-align:center;
                        font-size:24px;
                        font-weight:bold;">

                        CLIMENTOS TECHNOLOGIES

                    </td>

                </tr>

                <tr>

                    <td style="padding:35px;">

                        <h2>Hello %s,</h2>

                        <p>

                        Thank you for contacting
                        <b>Climentos Technologies</b>.

                        </p>

                        <p>

                        Your enquiry has been received successfully.

                        </p>

                        <div style="
                            background:#f4f8fc;
                            border-left:5px solid #0F4C81;
                            padding:20px;
                            margin:25px 0;">

                            <b>Reference Number</b>

                            <h2 style="color:#0F4C81;">

                                %s

                            </h2>

                        </div>

                        <p>

                        Our team will review your request
                        and get back to you within
                        <b>24 business hours.</b>

                        </p>

                        <br>

                        Regards,

                        <br>

                        <b>Climentos Technologies</b>

                    </td>

                </tr>

                <tr>

                    <td style="
                        background:#eeeeee;
                        text-align:center;
                        padding:20px;
                        font-size:12px;
                        color:#666;">

                        This is an automated email.

                    </td>

                </tr>

            </table>

        </body>

        </html>

        """.formatted(
                lead.getFullName(),
                lead.getReferenceNo());

}

    @Override
   public void sendAdminNotification(Lead lead) {

    SimpleMailMessage mail = new SimpleMailMessage();

    mail.setFrom(emailProperties.getFrom());

    mail.setTo(emailProperties.getAdmin());

    mail.setSubject("New Website Lead - " + lead.getReferenceNo());

    mail.setText("""
        A new lead has been received.

        Reference No : %s
        Name         : %s
        Email        : %s
        Phone        : %s
        Company      : %s
        Service      : %s
        Subject      : %s
        Country      : %s

        Message:

        %s
        """.formatted(
            lead.getReferenceNo(),
            lead.getFullName(),
            lead.getEmail(),
            lead.getPhone(),
            lead.getCompanyName(),
            lead.getServiceRequired(),
            lead.getSubject(),
            lead.getCountry(),
            lead.getMessage()));

    mailSender.send(mail);

}

}