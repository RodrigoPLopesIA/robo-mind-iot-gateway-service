package com.robomind.iot_gateway_service.robot_telemetry.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LocationTelemetry {
    Double latitude;

    Double longitude;

    Double altitude;

    Double speed;
}
