package com.javaweb.service.impl;

import com.javaweb.converter.BuildingConverter;
import com.javaweb.entity.AssignmentBuildingEntity;
import com.javaweb.entity.BuildingEntity;
import com.javaweb.entity.RentAreaEntity;
import com.javaweb.entity.UserEntity;
import com.javaweb.model.dto.BuildingDTO;
import com.javaweb.model.request.BuildingSearchRequest;
import com.javaweb.model.response.BuildingSearchResponse;
//import com.javaweb.repository.RentAreaRepository;
import com.javaweb.repository.AssignmentBuildingRepository;
import com.javaweb.repository.RentAreaRepository;
import com.javaweb.repository.UserRepository;
import com.javaweb.service.BuildingService;

import java.util.*;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaweb.builder.BuildingSearchBuilder;

import com.javaweb.converter.BuildingSearchBuilderConverter;

import com.javaweb.repository.BuildingRepository;



@Service
@Transactional

public class BuildingServiceImpl  implements BuildingService {
    @Autowired
    private BuildingRepository buildingRepository;
    @Autowired
    private RentAreaRepository rentAreaRepository;

    @Autowired
    private AssignmentBuildingRepository assignmentBuildingRepository;

    @Autowired
    private BuildingConverter buildingConverter;

    @Autowired
    private BuildingSearchBuilderConverter buildingSearchBuilderConverter;
    @Autowired
    private UserRepository userRepository;
//    @PersistenceContext
//    private EntityManager entityManager;

    @Override
    public List<BuildingSearchResponse> findAll(BuildingSearchRequest buildingSearchRequest)    {
        // TODO Auto-generated method stub
        List<BuildingEntity> buildingEntities = buildingRepository.findAll(buildingSearchRequest);
        List<BuildingSearchResponse> results = new ArrayList<>();
        for (BuildingEntity buildingEntity : buildingEntities) {
            BuildingSearchResponse buildingResponse = buildingConverter.toBuildingSearchResponseDTO(buildingEntity);
            results.add(buildingResponse);
        }
        return results;
    }


    @Override
    public BuildingDTO findById(long id) {
        Optional<BuildingEntity> buildingOptional = buildingRepository.findById(id);
        if(buildingOptional.isPresent()){
            BuildingDTO buildingDTO = buildingConverter.toBuildingDTO(buildingOptional.get());
            buildingDTO.setId(id);
            return buildingDTO;
        }
        return null;
    }

    @Override
    public void updateBuildingStaffs(Long buildingId, List<Long> newStaffIds) {
        List<AssignmentBuildingEntity> entities = assignmentBuildingRepository.findAllByBuildingEntity_Id(buildingId);
        if(entities != null ){
            assignmentBuildingRepository.deleteAll(entities);
        }
        BuildingEntity building = buildingRepository.findById(buildingId).get();
        List<AssignmentBuildingEntity> newEntities = new ArrayList<>();
        for(Long newStaffId : newStaffIds){
            UserEntity staff = userRepository.findById(newStaffId).get();
            AssignmentBuildingEntity assignmentBuildingEntity = new AssignmentBuildingEntity();
            assignmentBuildingEntity.setBuildingEntity(building);
            assignmentBuildingEntity.setUserEntity(staff);
            newEntities.add(assignmentBuildingEntity);
        }
        assignmentBuildingRepository.saveAll(newEntities);
    }

    @Override
    public BuildingEntity createBuilding(BuildingDTO buildingDTO) throws Exception {
        // TODO Auto-generated method stub
        BuildingEntity BuildingExist = buildingRepository.findByName(buildingDTO.getName());
        if(BuildingExist != null){
            throw new Exception("Name Building required not duplicate");
        }
        BuildingEntity buildingEntity = buildingConverter.toBuildingEntity(buildingDTO);
        buildingRepository.save(buildingEntity);
        if(!buildingEntity.getRentAreaEntity().isEmpty()){
            rentAreaRepository.saveAll(buildingEntity.getRentAreaEntity());
        }
        return buildingEntity;
    }
    @Override
    public BuildingEntity updateBuilding(BuildingDTO buildingDTO) throws Exception {
        // TODO Auto-generated method stub
        BuildingEntity buildingExist = buildingRepository.findByName(buildingDTO.getName());
        if(buildingExist != null && !buildingExist.getId().equals(buildingDTO.getId())){
            throw new Exception("Name Building required not duplicate");
        }
        BuildingEntity buildingEntity = buildingConverter.toBuildingEntity(buildingDTO);

        if(!buildingEntity.getRentAreaEntity().isEmpty()){
            rentAreaRepository.deleteAllByBuildingEntity_IdIn(Arrays.asList(buildingExist.getId()));
            rentAreaRepository.saveAll(buildingEntity.getRentAreaEntity());
        }
        buildingRepository.save(buildingEntity);
        return buildingEntity;
    }

    @Override
    public void deleteByIds(List<Long> ids) {
        // TODO Auto-generated method stub
        System.out.println("Successfully Deleted Building 11");
        if(ids != null || !ids.isEmpty()){
            assignmentBuildingRepository.deleteAllByBuildingEntity_IdIn(ids);
            rentAreaRepository.deleteAllByBuildingEntity_IdIn(ids);
            buildingRepository.deleteAllByIdIn(ids);
            System.out.println("Successfully Deleted Building");
        }
    }
}
