package com.devteria.notification.dto.httpClient;

import com.devteria.notification.dto.request.EmailRequest;
import com.devteria.notification.dto.response.EmailResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "notification-service", url = "${app.services.notification}")
public interface EmailClient {


    @PostMapping("/v3/smtp/email")
    public EmailResponse sendEmail(@RequestHeader("api-key") String apiKey,
                                   @RequestBody EmailRequest body);

}
