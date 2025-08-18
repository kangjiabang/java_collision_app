package com.hzdk.collision.enums;

/**
 * 障碍物类型
 */
public enum ObstacleType {
    OBSTACLE(3,"障碍物"),
    GROUND(1,"大地"),
    SKY(2,"天空");

    int code;
    String desc;

    ObstacleType(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
