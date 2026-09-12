package com.pgplatform.backend.whatsapp.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WhatsAppService {

    @Value("${whatsapp.enabled}")
    private boolean enabled;

    @Value("${whatsapp.phone-number-id}")
    private String phoneNumberId;

    @Value("${whatsapp.access-token}")
    private String accessToken;

    @Value("${whatsapp.api-version}")
    private String apiVersion;

    @Value("${whatsapp.template-name}")
    private String templateName;

    @Value("${whatsapp.template-language}")
    private String templateLanguage;


    private final RestClient restClient = RestClient.builder().build();


    public void sendRentDueReminder(
            String customerName,
            String mobileNumber,
            String dueDate,
            Double remainingAmount,
            String pgName
    ) {

        if (!enabled) {

            System.out.println(
                    "WhatsApp sending is disabled."
            );

            System.out.println(
                    "Reminder prepared for: "
                            + customerName
            );

            return;
        }


        if (phoneNumberId == null
                || phoneNumberId.isBlank()
                || accessToken == null
                || accessToken.isBlank()) {

            System.out.println(
                    "WhatsApp configuration is incomplete."
            );

            return;
        }


        String url =
                "https://graph.facebook.com/"
                        + apiVersion
                        + "/"
                        + phoneNumberId
                        + "/messages";


        Map<String, Object> requestBody =
                Map.of(
                        "messaging_product",
                        "whatsapp",

                        "to",
                        mobileNumber,

                        "type",
                        "template",

                        "template",
                        Map.of(
                                "name",
                                templateName,

                                "language",
                                Map.of(
                                        "code",
                                        templateLanguage
                                ),

                                "components",
                                List.of(
                                        Map.of(
                                                "type",
                                                "body",

                                                "parameters",
                                                List.of(

                                                        Map.of(
                                                                "type",
                                                                "text",
                                                                "text",
                                                                customerName
                                                        ),

                                                        Map.of(
                                                                "type",
                                                                "text",
                                                                "text",
                                                                String.valueOf(
                                                                        remainingAmount
                                                                )
                                                        ),

                                                        Map.of(
                                                                "type",
                                                                "text",
                                                                "text",
                                                                dueDate
                                                        ),

                                                        Map.of(
                                                                "type",
                                                                "text",
                                                                "text",
                                                                pgName
                                                        )
                                                )
                                        )
                                )
                        )
                );


        try {

            String response =
                    restClient.post()
                            .uri(url)
                            .header(
                                    HttpHeaders.AUTHORIZATION,
                                    "Bearer " + accessToken
                            )
                            .contentType(
                                    MediaType.APPLICATION_JSON
                            )
                            .body(requestBody)
                            .retrieve()
                            .body(String.class);


            System.out.println(
                    "WhatsApp message sent successfully."
            );

            System.out.println(
                    "WhatsApp API response: "
                            + response
            );

        } catch (Exception e) {

            System.out.println(
                    "Failed to send WhatsApp message."
            );

            System.out.println(
                    "Error: "
                            + e.getMessage()
            );
        }
    }
}