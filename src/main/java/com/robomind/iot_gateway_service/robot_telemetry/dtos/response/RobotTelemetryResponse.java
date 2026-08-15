package com.robomind.iot_gateway_service.robot_telemetry.dtos.response;

import com.robomind.iot_gateway_service.robot_telemetry.enums.RobotStatus;
import com.robomind.iot_gateway_service.robot_telemetry.models.*;
import lombok.Builder;

import java.time.Instant;

@Builder
public record RobotTelemetryResponse(

        String robotId,

        Instant timestamp,

        RobotStatus status,

        BatteryTelemetry battery,

        MotorTelemetry motors,

        TemperatureTelemetry temperatures,

        NetworkTelemetry network,

        ImuTelemetry imu,

        LocationTelemetry location,

        SystemTelemetry system,

        RobotState state,

        Instant createdAt,
        Instant updatedAt

) {
}
