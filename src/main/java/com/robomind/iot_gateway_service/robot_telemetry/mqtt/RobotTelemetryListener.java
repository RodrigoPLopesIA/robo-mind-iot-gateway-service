package com.robomind.iot_gateway_service.robot_telemetry.mqtt;

import com.robomind.iot_gateway_service.robot_telemetry.dtos.request.RobotTelemetryRequest;
import com.robomind.iot_gateway_service.robot_telemetry.services.RobotTelemetryService;
import lombok.RequiredArgsConstructor;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class RobotTelemetryListener {

    private final RobotTelemetryService service;
    private final ObjectMapper objectMapper;

    @ServiceActivator(inputChannel = "mqttInputChannel")
    public void receive(Message<?> message) {

        try {
            String payload = message.getPayload().toString();

            RobotTelemetryRequest telemetry =
                    objectMapper.readValue(
                            payload,
                            RobotTelemetryRequest.class
                    );

            service.save(telemetry);

            System.out.println("Mensagem recebida: " + telemetry);

        } catch (Exception e) {
            System.err.println(
                    "Erro ao processar telemetria: " + e.getMessage()
            );
        }
    }
}