package com.hzdk.collision.service;

import com.hzdk.collision.enums.ObstacleType;
import com.hzdk.collision.model.Building;
import com.hzdk.collision.repository.BuildingRepository;
import com.hzdk.collision.utils.GeoUtils;
import org.locationtech.jts.geom.Coordinate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CollisionService {

    @Autowired
    private BuildingRepository buildingRepository;

    public Map<String, Object> checkCollision(double longitude, double latitude, double height, double collisionDistance) {
        List<Building> buildings = buildingRepository.findCollidingBuildings(longitude, latitude, collisionDistance, height);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);

        boolean hasBuildings = !buildings.isEmpty() ? true : false;
        response.put("is_collision", hasBuildings);
        response.put("type", hasBuildings ? ObstacleType.OBSTACLE.getCode() : ObstacleType.SKY.getCode());
        if (hasBuildings) {
            response.put("id",buildings.get(0).getBuildingId());
        }

        if (!buildings.isEmpty()) {
            response.put("building_infos", buildings);
        }

        return response;
    }


    public Map<String, Object> isContains(double longitude, double latitude) {

        // 定义经纬度范围
        double minLon = 119.9384401375432;
        double maxLon = 120.03013724921674;
        double minLat = 30.261852568883025;
        double maxLat = 30.31701791606819;

        // 构造矩形多边形（按顺时针或逆时针顺序，必须闭合）
        Coordinate[] polygonCoords = new Coordinate[] {
                new Coordinate(minLon, minLat), // 左下角
                new Coordinate(maxLon, minLat),  // 右下角
                new Coordinate(maxLon, maxLat),  // 右上角
                new Coordinate(minLon, maxLat),  // 左上角
                new Coordinate(minLon, minLat)   // 回到起点（闭合）
        };

        boolean isInside = GeoUtils.isInPolygon(longitude, latitude, polygonCoords);


        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("is_contains", isInside);
        response.put("longitude", longitude);
        response.put("latitude", latitude);

        return response;
    }
}