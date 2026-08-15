package com.robomind.iot_gateway_service.robot_telemetry.repository;

import com.robomind.iot_gateway_service.robot_telemetry.models.RobotTelemetry;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RobotTelemetryRepository extends MongoRepository<RobotTelemetry, String> {

}
