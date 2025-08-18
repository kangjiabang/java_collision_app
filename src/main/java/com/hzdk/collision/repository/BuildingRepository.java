package com.hzdk.collision.repository;

import com.hzdk.collision.model.Building;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BuildingRepository extends JpaRepository<Building, Long> {

    //按距离升序（从近到远）
    @Query(value = """

            SELECT *,
        ST_Distance(
            CAST(geom AS geography),
            CAST(ST_SetSRID(ST_MakePoint(:longitude, :latitude), 4326) AS geography)
        ) AS distance
    FROM hzdk_buildings
    WHERE ST_DWithin(
        CAST(geom AS geography),
        CAST(ST_SetSRID(ST_MakePoint(:longitude, :latitude), 4326) AS geography),
        :distance
    )
    AND :height < building_height
    ORDER BY distance;  
    """, nativeQuery = true)
    List<Building> findCollidingBuildings(
            @Param("longitude") double longitude,
            @Param("latitude") double latitude,
            @Param("distance") double distance,
            @Param("height") double height
    );
}