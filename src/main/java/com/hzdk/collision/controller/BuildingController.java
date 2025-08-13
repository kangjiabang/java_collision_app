package com.hzdk.collision.controller;

import com.hzdk.collision.service.BuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class BuildingController {

    @Autowired
    private BuildingService buildingService;

    @PostMapping("/insert_buildings_info")
    public Map<String, Object> insertBuildings(@RequestParam String filePath) {
        return buildingService.insertBuildingsFromFile(filePath);
    }

    @PutMapping("/update")
    public Map<String, Object> updateBuildings() {
        return buildingService.updateAllBuildings();
    }
}