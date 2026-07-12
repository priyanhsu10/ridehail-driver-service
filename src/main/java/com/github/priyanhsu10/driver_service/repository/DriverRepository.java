package com.github.priyanhsu10.driver_service.repository;

import com.github.priyanhsu10.driver_service.entities.DriverEntity;
import org.springframework.data.repository.ListCrudRepository;

public interface DriverRepository extends ListCrudRepository<DriverEntity, Long> {
}
