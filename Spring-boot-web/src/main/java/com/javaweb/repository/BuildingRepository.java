package com.javaweb.repository;

import com.javaweb.entity.BuildingEntity;
//import com.javaweb.repository.custom.BuildingRepositoryCustom;
import com.javaweb.model.request.BuildingSearchRequest;
import com.javaweb.repository.custom.BuildingRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface BuildingRepository extends JpaRepository<BuildingEntity, Long>, BuildingRepositoryCustom {
    List<BuildingEntity> findAll(BuildingSearchRequest buildingSearchRequest);
    void deleteAllByIdIn(List<Long> ids);
    BuildingEntity findByName(String name);
}
