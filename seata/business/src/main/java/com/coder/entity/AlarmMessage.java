package com.coder.entity;

import lombok.Data;

import java.util.List;

@Data
public class AlarmMessage {
    private int scopeId;
    private String scope;
    private String name;
    private String id0;
    private String id1;
    private String ruleName;
    private String alarmMessage;
    private long startTime;
    private List<Tag> tags;
    @Data
    public static class Tag{
        public String key;
        public String value;
    }
}
