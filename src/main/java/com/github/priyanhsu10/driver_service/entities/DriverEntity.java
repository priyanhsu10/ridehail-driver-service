package com.github.priyanhsu10.driver_service.entities;

import com.ridehail.driver.grpc.DriverStatus;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("drivers")
@Getter
@Setter
public class DriverEntity {
    @Id
    private long driverId;
    private String name ;
    private String vehiclePlate ;
    private double rating ;
    private DriverStatus  status;
}
