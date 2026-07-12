package com.github.priyanhsu10.driver_service.service;

import com.github.priyanhsu10.driver_service.entities.DriverEntity;
import com.github.priyanhsu10.driver_service.repository.DriverRepository;
import com.ridehail.driver.grpc.*;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import java.util.Optional;
@GrpcService
public class DriverGrpcService extends DriverServiceGrpc.DriverServiceImplBase {
    private final DriverRepository repository;

    public DriverGrpcService(DriverRepository repository) {
        this.repository = repository;
    }

    @Override
    public void getDriver(GetDriverRequest request, StreamObserver<Driver> responseObserver) {
        DriverEntity entity = repository.findById(request.getDriverId()).orElseThrow(() -> new RuntimeException("Driver NOT FOUND with id " + request.getDriverId()));

        responseObserver.onNext(Driver.newBuilder()
                .setDriverId(entity.getDriverId())
                .setName(entity.getName())
                .setRating(entity.getRating())
                .setVehiclePlate(entity.getVehiclePlate())
                .setStatus(entity.getStatus()).build());
        responseObserver.onCompleted();
    }

    @Override
    public void updateAvailability(UpdateAvailabilityRequest request, StreamObserver<UpdateAvailabilityResponse> responseObserver) {

        Optional<DriverEntity> entity= repository.findById(request.getDriverId());
        if(entity.isEmpty()){
            responseObserver.onError(new RuntimeException("Driver not found "));
            responseObserver.onCompleted();
            return;
        }
        entity.get().setStatus(request.getStatus());
        repository.save(entity.get());
    }
}
