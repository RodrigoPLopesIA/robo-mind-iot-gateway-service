package com.robomind.iot_gateway_service.robot_telemetry.models;


import com.robomind.iot_gateway_service.robot_telemetry.enums.RobotStatus;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Builder
@Document(value = "robot_telemetry")
public class RobotTelemetry {

    @Id
    String id;

    String robotId;

    Instant timestamp;

    RobotStatus status;

    BatteryTelemetry battery;

    MotorTelemetry motors;

    TemperatureTelemetry temperatures;

    NetworkTelemetry network;

    ImuTelemetry imu;

    LocationTelemetry location;

    SystemTelemetry system;

    RobotState state;

    @CreatedDate
    Instant createdAt;

    @LastModifiedDate
    Instant updatedAt;
}
