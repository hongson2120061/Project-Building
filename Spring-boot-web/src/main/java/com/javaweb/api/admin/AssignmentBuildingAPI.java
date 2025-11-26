package com.javaweb.api.admin;

import com.javaweb.model.dto.AssignmentBuildingDTO;
import com.javaweb.model.response.ResponseDTO;
import com.javaweb.service.BuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/assign")
public class AssignmentBuildingAPI {
    @Autowired
    private BuildingService buildingService;
    @PostMapping
    public ResponseEntity<?> updataAssignment(@RequestBody AssignmentBuildingDTO assignmentBuildingDTO){
        ResponseDTO responseDTO = new ResponseDTO();
        if(assignmentBuildingDTO.getBuildingId()==null){
            responseDTO.setMessage("Validation Failed: Building Is Null");
            return ResponseEntity.badRequest().body(responseDTO);
        }
        // .... xuong service xu ly
        buildingService.updateBuildingStaffs(assignmentBuildingDTO.getBuildingId(),assignmentBuildingDTO.getStaffs());

        responseDTO.setMessage("Assigment Building updated successfully");
        responseDTO.setData(assignmentBuildingDTO.getStaffs());
        return ResponseEntity.ok().body(responseDTO);
    }

}
