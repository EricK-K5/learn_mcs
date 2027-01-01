package com.devteria.notification.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.List;


@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults( level = lombok.AccessLevel.PRIVATE)
public class EmailRequest {
    Sender sender;
    List<Recepient> to;
    String subject;
    String htmlContent;
}
