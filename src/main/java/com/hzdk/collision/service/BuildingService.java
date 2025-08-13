package com.hzdk.collision.service;

import com.hzdk.collision.model.Building;
import com.hzdk.collision.repository.BuildingRepository;
import com.hzdk.collision.utils.IdGenerator;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.io.WKTReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.*;
import java.util.HashMap;
import java.util.Map;

@Service
public class BuildingService {

    private static final Logger log = LoggerFactory.getLogger(BuildingService.class);
    @Autowired
    private BuildingRepository buildingRepository;

    private final WKTReader wktReader = new WKTReader();


    public Map<String, Object> insertBuildingsFromFile(String filePath) {
        Path path = Paths.get(filePath);
        long successCount = 0, errorCount = 0;
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                try {
                    processSingleRecord(line);
                    successCount++;
                } catch (Exception e) {
                    log.info("error to insert ",e);
                    errorCount++;
                }
            }
        } catch (IOException e) {
            return Map.of("success", false, "code", 500, "errorMsg", "File read error");
        }

        long totalCount = successCount + errorCount;
        double successRate = totalCount > 0 ? (double) successCount / totalCount * 100 : 0;

        return Map.of(
                "success", true,
                "code", 200,
                "data", Map.of(
                        "success_count", successCount,
                        "error_count", errorCount,
                        "total_count", totalCount,
                        "success_rate", successRate
                )
        );
    }

    private void processSingleRecord(String line) throws Exception {
        // 分割 geom 和 height
        int lastCommaIndex = line.lastIndexOf(',');
        if (lastCommaIndex < 0) {
            throw new IllegalArgumentException("Invalid line format, no comma found: " + line);
        }

        String wkt = line.substring(0, lastCommaIndex).trim();
        String heightStr = line.substring(lastCommaIndex + 1).trim();

        // geom 可能还带双引号，去掉
        if (wkt.startsWith("\"") && wkt.endsWith("\"")) {
            wkt = wkt.substring(1, wkt.length() - 1);
        }

        // height 也可能带双引号，去掉
        if (heightStr.startsWith("\"") && heightStr.endsWith("\"")) {
            heightStr = heightStr.substring(1, heightStr.length() - 1);
        }

        // 解析 WKT 为 Geometry
        Geometry geometry = wktReader.read(wkt);

        // 解析高度
        double height = Double.parseDouble(heightStr);

        // 创建实体
        Building building = new Building();
        building.setBuildingId(IdGenerator.generateBuildingIdPureCode(wkt));
        building.setGeom(geometry);
        building.setBuildingHeight(height);

        // 保存
        buildingRepository.save(building);
    }

    public Map<String, Object> updateAllBuildings() {
        // 更新逻辑
        return Map.of("success", true, "code", 200, "message", "Updated successfully");
    }
}