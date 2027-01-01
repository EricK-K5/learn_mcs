package com.devteria.notification.service;

import com.devteria.notification.dto.httpClient.EmailClient;
import com.devteria.notification.dto.request.EmailRequest;
import com.devteria.notification.dto.request.SendEmailRequest;
import com.devteria.notification.dto.request.Sender;
import com.devteria.notification.dto.response.EmailResponse;
import com.devteria.notification.exception.AppException;
import com.devteria.notification.exception.ErrorCode;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true,level = lombok.AccessLevel.PRIVATE)
public class EmailService {
    EmailClient emailClient;
    @NonFinal
    @Value("${app.services.api-key}")
    String apiKey;

    public EmailResponse sendEmail(SendEmailRequest sendEmailRequest){
        log.info("Nhận từ Postman: {}", sendEmailRequest);
        EmailRequest emailRequest = EmailRequest.builder()
                .sender(Sender.builder()
                        .email("Book@gmail.com")
                        .name("Bookteria")
                        .build())
                .subject(sendEmailRequest.getSubject())
                .htmlContent(sendEmailRequest.getHtmlContent())
                .to(List.of(sendEmailRequest.getTo()))

                .build();

        log.info("Gửi sang Brevo: {}", emailRequest);
        try {
            return emailClient.sendEmail(apiKey, emailRequest);
        } catch (FeignException e) {
            log.error("Brevo error - status: {}, body: {}",
                    e.status(), e.contentUTF8());

            throw new AppException(ErrorCode.CANNOT_SEND_EMAIL);
        }
    }
}
