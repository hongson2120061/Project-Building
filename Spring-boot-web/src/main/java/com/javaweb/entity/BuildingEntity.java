package com.javaweb.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "building")
public class BuildingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name", unique = true)
    private String name;
    @Column(name = "street")
    private String street;
    @Column(name = "ward")
    private String ward;
    @Column(name = "district")
    private String district;
    @Column(name = "structure")
    private String structure;
    @Column(name = "numberofbasement")
    private Long numberOfBasement;


    @Column(name = "floorarea")
    private Long floorArea;
    @Column(name = "direction")
    private String direction;
    @Column(name = "level")
    private String level;


    @Column(name = "rentprice", nullable = false)
    private Long rentPrice;
    @Column(name = "rentpricedescription")
    private String rentPriceDescription;
    @Column(name = "servicefee")
    private String serviceFee;
    @Column(name = "carfee")
    private String carFee;
    @Column(name = "motofee")
    private String motorbikeFee;
    @Column(name = "overtimefee")
    private String overtimeFee;
    @Column(name = "waterfee")
    private String waterFee;


    @Column(name = "electricityfee")
    private String electricityFee;
    @Column(name = "deposit")
    private String deposit;
    @Column(name = "payment")
    private String payment;
    @Column(name = "renttime")
    private String rentTime;


    @Column(name = "decorationtime")
    private String decorationTime;
    @Column(name = "brokeragefee")
    private Long brokerageFee;
    @Column(name = "type")
    private String type;
    @Column(name = "note")
    private String note;
    @Column(name = "linkofbuilding")
    private String linkOfBuilding;
    @Column(name = "map")
    private String map;
    @Column(name = "avatar")
    private String avatar;
    @Column(name = "createddate")
    private LocalDate createdDate;
    @Column(name = "modifieddate")
    private LocalDate modifiedDate;
    @Column(name = "createdby")
    private String createdBy;
    @Column(name = "modifiedby")
    private String modifiedBy;


    @Column(name = "managername")
    private String managerName;
    @Column(name = "managerphone")
    private String managerPhone;

//    @ManyToOne
//    @JoinColumn(name = "districtid", nullable = false)
//    @JsonBackReference
//    private DistrictEntity districtEntity;

    @OneToMany(mappedBy = "buildingEntity", fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<RentAreaEntity> rentAreaEntity;

    @OneToMany(mappedBy = "buildingEntity", fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<AssignmentBuildingEntity> assignmentBuildingEntity;
}
