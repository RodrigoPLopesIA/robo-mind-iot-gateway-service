package com.robomind.iot_gateway_service.robot_telemetry.models;

import com.robomind.iot_gateway_service.robot_telemetry.enums.RobotMode;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RobotState {
    RobotMode mode;

    Boolean moving;

    Boolean emergencyStop;
}
