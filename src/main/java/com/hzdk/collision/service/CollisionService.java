package com.hzdk.collision.service;

import com.hzdk.collision.model.Building;
import com.hzdk.collision.repository.BuildingRepository;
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
        response.put("status", "success");
        response.put("is_collision", !buildings.isEmpty());

        if (!buildings.isEmpty()) {
            response.put("building_infos", buildings);
        }

        return response;
    }
}