package com.javaweb.repository.custom.impl;

import java.lang.reflect.Field;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceContextType;
import javax.persistence.Query;
import com.javaweb.entity.BuildingEntity;
import com.javaweb.model.request.BuildingSearchRequest;
import com.javaweb.repository.custom.BuildingRepositoryCustom;
import com.javaweb.utils.StringUtils;
import org.springframework.stereotype.Repository;

@Repository
public class BuildingRepositoryImpl implements BuildingRepositoryCustom {
    @PersistenceContext(type = PersistenceContextType.TRANSACTION)
    private EntityManager entityManager;
    private void buildJoin(BuildingSearchRequest buildingSearchRequest, StringBuilder join) {
        if (buildingSearchRequest.getStaffId() != null) {
            join.append(" JOIN assignmentbuilding asb on asb.buildingid = b.id ");
        }
        if (buildingSearchRequest.getAreaFrom() != null || buildingSearchRequest.getAreaTo() != null) {
            join.append(" join rentarea on rentarea.buildingid = b.id ");
        }
    }

    private void buildCondition(BuildingSearchRequest buildingSearchRequest, StringBuilder where) {
        try {
            Field[] fields = BuildingSearchRequest.class.getDeclaredFields();
            for (Field item : fields) {
                item.setAccessible(true);
                String key = item.getName();
                if (!key.equals("staffId") && !key.equals("typeCode")
                        && !key.startsWith("area")
                        && !key.startsWith("rentPrice")) {
                    Object value = item.get(buildingSearchRequest);
                    if (value != null && value != "") {
                        if (StringUtils.isNumber(value.toString())) {
                            where.append(" AND b." + key + " = " + value.toString());
                        } else {
                            where.append(" AND b." + key + " Like '%" + value.toString() + "%' ");
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Long staffId = buildingSearchRequest.getStaffId();
        if (staffId != null) {
            where.append(" AND asb.staffid = " + staffId);
        }
        Long rentAreaFrom = buildingSearchRequest.getAreaFrom();
        Long rentAreaTo = buildingSearchRequest.getAreaTo();
        if (rentAreaFrom != null) {
            where.append(" AND rentarea.value >= " + rentAreaFrom);
        }
        if (rentAreaTo != null) {
            where.append(" AND rentarea.value <= " + rentAreaTo);
        }
        List<String> typeCode = buildingSearchRequest.getTypeCode();
        if (typeCode != null && !typeCode.isEmpty()) {
            String pattern = String.join("|", typeCode);
            where.append(" AND b.type REGEXP '" + pattern + "'");
        }
        Long rentPriceFrom = buildingSearchRequest.getRentPriceFrom();
        Long rentPriceTo = buildingSearchRequest.getRentPriceTo();
        if (rentPriceFrom != null) {
            where.append(" AND b.rentprice >= " + rentPriceFrom);
        }
        if (rentPriceTo != null) {
            where.append(" AND b.rentprice <= " + rentPriceTo);
        }
    }

    @Override
    public List<BuildingEntity> findAll(BuildingSearchRequest buildingSearchRequest)
    {
        // TODO Auto-generated method stub
        StringBuilder sql = new StringBuilder("SELECT b.* FROM building b ");
        StringBuilder where = new StringBuilder("  WHERE 1=1 ");
        buildJoin(buildingSearchRequest, sql);
        buildCondition(buildingSearchRequest, where);
        sql.append(where).append(" GROUP BY b.id ORDER BY b.id DESC");
        System.out.println(sql.toString());
        Query query = entityManager.createNativeQuery(sql.toString(), BuildingEntity.class);
        return query.getResultList();
    }
}
