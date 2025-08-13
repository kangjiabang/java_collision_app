package com.hzdk.collision.utils;

import java.nio.charset.StandardCharsets;

public class IdGenerator {

    public static long generateBuildingIdPureCode(String wktGeom) {
        final long FNV_64_PRIME = 0x100000001b3L;
        long hash = 0xcbf29ce484222325L; // FNV offset basis

        byte[] data = wktGeom.getBytes(StandardCharsets.UTF_8);
        for (byte b : data) {
            hash ^= (b & 0xff);
            hash *= FNV_64_PRIME;
        }

        // 确保为正数
        if (hash < 0) {
            hash = -hash;
        }

        // 如果是0，设为1
        if (hash == 0) {
            hash = 1;
        }

        return hash;
    }

    public static void main(String[] args) {
        String wkt = "MULTIPOLYGON(((119.9397354 30.2756642,119.9397354 30.2756912,119.9397354 30.2757181)))";
        long id = generateBuildingIdPureCode(wkt);
        System.out.println("Generated ID: " + id);
    }
}
