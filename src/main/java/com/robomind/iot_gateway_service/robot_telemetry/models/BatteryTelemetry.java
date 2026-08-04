package com.robomind.iot_gateway_service.robot_telemetry.models;

import lombok.Builder;
import lombok.Data;
@Data
@Builder
public class BatteryTelemetry {

    Integer percentage;

    Double voltage;

    Double current;

    Double temperature;

    Boolean charging;

    Integer estimatedRemainingMinutes;
}
