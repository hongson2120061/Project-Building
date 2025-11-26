package com.javaweb.repository;
import java.util.List;

import com.javaweb.entity.RentAreaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RentAreaRepository  extends JpaRepository<RentAreaEntity, Long> {
    void deleteByIdIn(List<Long> ids);
    void deleteAllByBuildingEntity_IdIn(List<Long> ids);
}
