package com.hzdk.collision.utils;

import org.locationtech.jts.geom.*;

public class GeoUtils {
    public static boolean isInPolygon(double lon, double lat, Coordinate[] polygonCoords) {
        GeometryFactory gf = new GeometryFactory();
        Coordinate coord = new Coordinate(lon, lat); // JTS 使用 x=经度, y=纬度
        Point point = gf.createPoint(coord);

        LinearRing ring = gf.createLinearRing(polygonCoords);
        Polygon polygon = gf.createPolygon(ring, null);

        return polygon.covers(point);
    }

    public static void main(String[] args) {
        // 定义一个多边形（杭州西湖大致范围）
        Coordinate[] polygonCoords = new Coordinate[] {
                new Coordinate(120.12, 30.25),
                new Coordinate(120.13, 30.25),
                new Coordinate(120.13, 30.24),
                new Coordinate(120.12, 30.24),
                new Coordinate(120.12, 30.25) // 必须闭合
        };

        double testLat = 30.245;
        double testLon = 120.125;

        boolean isInside = isInPolygon(testLon,testLat,  polygonCoords);
        System.out.println("Is inside polygon? " + isInside); // true or false
    }
}