package com.javaweb.entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDate;
//
@Getter
@Setter
@Entity
@Table(name="assignmentbuilding")
public class AssignmentBuildingEntity extends BaseEntity{
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//    @Column(name = "staffid")
//    private Long staffId;
//    @Column(name = "buildingid")
//    private Long buildingId;
//    @Column(name = "createddate")
//    private LocalDate createdDate;
//    @Column(name = "modifieddate")
//    private LocalDate modifiedDate;
//    @Column(name = "createdby")
//    private String createdBy;
//    @Column(name = "modifiedby")
//    private String modifiedBy;

    @ManyToOne
    @JoinColumn(name = "buildingid", nullable = false)
    @JsonBackReference
    private BuildingEntity buildingEntity;


    @ManyToOne
    @JoinColumn(name = "staffid", nullable = false)
    @JsonBackReference
    private UserEntity userEntity;

}
