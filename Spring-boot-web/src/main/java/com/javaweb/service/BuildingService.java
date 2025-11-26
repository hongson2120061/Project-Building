package com.javaweb.service;

import com.javaweb.entity.BuildingEntity;
import com.javaweb.entity.UserEntity;
import com.javaweb.model.dto.BuildingDTO;
import com.javaweb.model.request.BuildingSearchRequest;
import com.javaweb.model.response.BuildingSearchResponse;
import com.javaweb.model.response.ResponseDTO;

import java.util.List;
import java.util.Map;

public interface BuildingService {
    List<BuildingSearchResponse> findAll(BuildingSearchRequest buildingSearchRequest);

    BuildingEntity createBuilding(BuildingDTO buildingDTO) throws Exception;

    BuildingEntity updateBuilding(BuildingDTO buildingDTO)throws Exception;
    BuildingDTO findById(long id) ;
    void updateBuildingStaffs(Long buildingId, List<Long> newStaffIds);
//
    void deleteByIds(List<Long> ids);
}
