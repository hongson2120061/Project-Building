package com.javaweb.api.admin;

import com.javaweb.entity.BuildingEntity;
import com.javaweb.entity.UserEntity;
import com.javaweb.enums.District;
import com.javaweb.enums.RentType;
import com.javaweb.exception.ValidateDataBuildingException;
import com.javaweb.model.dto.BuildingDTO;
import com.javaweb.model.response.BuildingSearchResponse;
import com.javaweb.model.response.ResponseDTO;
import com.javaweb.model.response.StaffResponseDTO;
import com.javaweb.repository.UserRepository;
import com.javaweb.service.BuildingService;
import com.javaweb.service.impl.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RequestMapping("/api/buildings")
@RestController
public class BuildingAPI {
    @Autowired
    private BuildingService buildingService;


    private final UserRepository userRepository;
    @Autowired
    private UserService userService;

    public BuildingAPI(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public static void validateDataBuilding(BuildingDTO buildingDTO) {
        if (buildingDTO.getName() == null || buildingDTO.getName().isEmpty()
                || buildingDTO.getNumberOfBasement() == null) {
            throw new ValidateDataBuildingException("Name or NumberOfBasement Is Null");
        }
    }

    @PostMapping()
//    @GetMapping("/admin/building-edit")
    public ResponseEntity<?> createBuilding(@Valid @RequestBody BuildingDTO buildingDTO, BindingResult bindingResult) throws Exception {
//        public Object createBuilding(@Valid @RequestBody BuildingDTO buildingDTO, BindingResult bindingResult) {
        // project 2
//        System.out.println(buildingDTO);
        ResponseDTO responseDTO = new ResponseDTO();
        try {
            if (bindingResult.hasErrors()) {
                List<String> errors = bindingResult.getFieldErrors()
                        .stream()
                        .map(FieldError::getDefaultMessage)
                        .collect(Collectors.toList());
                responseDTO.setMessage("Validation Error");
                responseDTO.setData(errors);
                return ResponseEntity.badRequest().body(responseDTO);
            }

        } catch (Exception ex) {
            responseDTO.setMessage("Internal Server Error");
            responseDTO.setDetail(ex.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseDTO);
        }
        BuildingEntity buildingEntity = buildingService.createBuilding(buildingDTO);
        responseDTO.setData(buildingEntity);
        responseDTO.setMessage("Create Building Successful");
//        return ResponseEntity.status(HttpStatus.OK).body(responseDTO);
        return ResponseEntity.ok(responseDTO);
//        return responseDTO;
    }


    @PutMapping
    public ResponseEntity<?> updateBuilding(@Valid @RequestBody BuildingDTO buildingDTO, BindingResult bindingResult) throws Exception {
        // project 2
        System.out.println(buildingDTO);
        ResponseDTO responseDTO = new ResponseDTO();
        try {
            if (bindingResult.hasErrors()) {
                List<String> errors = bindingResult.getFieldErrors()
                        .stream()
                        .map(FieldError::getDefaultMessage)
                        .collect(Collectors.toList());
                responseDTO.setMessage("Validation Failed");
                responseDTO.setData(errors);
                return ResponseEntity.badRequest().body(responseDTO);
            }

        } catch (Exception ex) {
            responseDTO.setMessage("Internal Server Error voi loi cap nhat");
            responseDTO.setDetail(ex.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseDTO);
        }
        responseDTO.setData(buildingService.updateBuilding(buildingDTO));
        responseDTO.setMessage("Complete");
//        return responseDTO;
//        return ResponseEntity.status(HttpStatus.OK).body(responseDTO);
        return ResponseEntity.ok(responseDTO);
    }


    @GetMapping("{id}/staffs")
    public ResponseEntity<?> loadStaffs(@PathVariable Long id) {
        ResponseDTO responseDTO = userService.loadStaffsByBuildingId(id);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("{ids}")
    public ResponseEntity<?> deleteBuildings(@PathVariable List<Long> ids) {
        ResponseDTO responseDTO = new ResponseDTO();
        buildingService.deleteByIds(ids);
        responseDTO.setMessage("Delete Building Success");
        return ResponseEntity.ok(responseDTO);
    }

}
