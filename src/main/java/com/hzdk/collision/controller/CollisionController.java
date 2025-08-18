package com.hzdk.collision.controller;

import com.hzdk.collision.service.CollisionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class CollisionController {

    @Autowired
    private CollisionService collisionService;

    @GetMapping("/collision_info")
    public Map<String, Object> getCollisionInfo(
            @RequestParam double longitude,
            @RequestParam double latitude,
            @RequestParam(defaultValue = "2")  double height,
            @RequestParam(defaultValue = "2") double collisionDistance) {

        return collisionService.checkCollision(longitude, latitude, height, collisionDistance);
    }

    @GetMapping("/is_contains")
    public Map<String, Object> isContains(
            @RequestParam double longitude,
            @RequestParam double latitude) {

        return collisionService.isContains(longitude, latitude);
    }


}