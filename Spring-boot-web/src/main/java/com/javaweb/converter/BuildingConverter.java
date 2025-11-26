package com.javaweb.converter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;


import com.javaweb.entity.BuildingEntity;
import com.javaweb.entity.RentAreaEntity;
import com.javaweb.enums.District;
import com.javaweb.model.dto.BuildingDTO;
import com.javaweb.model.response.BuildingSearchResponse;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;



@Component
public class BuildingConverter {

    @Autowired
    private ModelMapper modelMapper;

    @PersistenceContext
    private EntityManager entityManager;

    // DTO -> Entity
    public BuildingEntity toBuildingEntity(BuildingDTO buildingDTO) {
        BuildingEntity buildingEntity = modelMapper.map(buildingDTO, BuildingEntity.class);
        List<RentAreaEntity> areaEntities = new ArrayList<RentAreaEntity>();
        String types = buildingDTO.getTypeCode().stream().map(i->i.toString()).collect(Collectors.joining(","));
        String[] rentAreaList = buildingDTO.getRentArea().split(",");
        for(String rentArea : rentAreaList){
            RentAreaEntity rentAreaEntity = new RentAreaEntity();
            rentAreaEntity.setValue(Long.valueOf(rentArea));
            rentAreaEntity.setBuildingEntity(buildingEntity);
            areaEntities.add(rentAreaEntity);
        }
        buildingEntity.setType(types);
        buildingEntity.setRentAreaEntity(areaEntities);
        return buildingEntity;
    }

    // Entity -> DTO
    public BuildingSearchResponse toBuildingSearchResponseDTO(BuildingEntity buildingEntity) {
        BuildingSearchResponse buildingSearchResponse = modelMapper.map(buildingEntity, BuildingSearchResponse.class);
        buildingSearchResponse.setAddress(buildingEntity.getStreet() + ", " + buildingEntity.getWard() + ", " + District.getDistrict().get(buildingEntity.getDistrict()));
        StringBuilder rentAreaValue = new StringBuilder("");
        rentAreaValue.append(buildingEntity.getRentAreaEntity().stream().map(i -> i.getValue().toString())
                .collect(Collectors.joining(",")));
        buildingSearchResponse.setRentArea(rentAreaValue.toString());
        return buildingSearchResponse;
    }

    //Entity ->BuildingDTO
    public BuildingDTO toBuildingDTO(BuildingEntity buildingEntity) {
        BuildingDTO buildingDTO = modelMapper.map(buildingEntity, BuildingDTO.class);
        StringBuilder rentAreaValue = new StringBuilder("");
        rentAreaValue.append(buildingEntity.getRentAreaEntity().stream().map(i -> i.getValue().toString()).collect(Collectors.joining(",")));
        buildingDTO.setRentArea(rentAreaValue.toString());
        List<String> typeCode=new ArrayList<>();
        typeCode.addAll(Arrays.asList(buildingEntity.getType().split(",")));
        buildingDTO.setTypeCode(typeCode);
        return buildingDTO;
    }
}
