package com.robomind.iot_gateway_service.robot_telemetry.services;

import com.robomind.iot_gateway_service.robot_telemetry.dtos.request.RobotTelemetryRequest;
import com.robomind.iot_gateway_service.robot_telemetry.dtos.response.RobotTelemetryResponse;
import com.robomind.iot_gateway_service.robot_telemetry.models.RobotTelemetry;
import com.robomind.iot_gateway_service.robot_telemetry.repository.RobotTelemetryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RobotTelemetryService {


    public RobotTelemetryRepository robotTelemetryRepository;

    public RobotTelemetryService(RobotTelemetryRepository robotTelemetryRepository) {
        this.robotTelemetryRepository = robotTelemetryRepository;
    }


    public RobotTelemetryResponse save(RobotTelemetryRequest robotTelemetry) {
        var telemetry = toTelemetry(robotTelemetry);
        RobotTelemetry savedTelemetry = robotTelemetryRepository.save(telemetry);
        return toRobotTelemetryResponse(savedTelemetry);
    }

    private RobotTelemetry toTelemetry(RobotTelemetryRequest robotTelemetry) {
        return RobotTelemetry.builder()
                .robotId(robotTelemetry.robotId())
                .timestamp(robotTelemetry.timestamp())
                .status(robotTelemetry.status())
                .battery(robotTelemetry.battery())
                .motors(robotTelemetry.motors())
                .temperatures(robotTelemetry.temperatures())
                .network(robotTelemetry.network())
                .imu(robotTelemetry.imu())
                .location(robotTelemetry.location())
                .system(robotTelemetry.system())
                .state(robotTelemetry.state())
                .build();
    }
    private RobotTelemetryResponse toRobotTelemetryResponse(RobotTelemetry robotTelemetry) {
        return RobotTelemetryResponse.builder()
                .robotId(robotTelemetry.getRobotId())
                .timestamp(robotTelemetry.getTimestamp())
                .status(robotTelemetry.getStatus())
                .battery(robotTelemetry.getBattery())
                .motors(robotTelemetry.getMotors())
                .temperatures(robotTelemetry.getTemperatures())
                .network(robotTelemetry.getNetwork())
                .imu(robotTelemetry.getImu())
                .location(robotTelemetry.getLocation())
                .system(robotTelemetry.getSystem())
                .state(robotTelemetry.getState())
                .createdAt(robotTelemetry.getCreatedAt())
                .updatedAt(robotTelemetry.getUpdatedAt())
                .build();
    }
}
