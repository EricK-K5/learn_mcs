package com.devteria.notification.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults( level = lombok.AccessLevel.PRIVATE)
public class SendEmailRequest {
        Recepient to;
        String subject;
        String htmlContent;
}
