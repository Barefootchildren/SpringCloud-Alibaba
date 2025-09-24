package com.coder.config;

import lombok.Data;
import org.springframework.cloud.gateway.handler.predicate.AbstractRoutePredicateFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

@Component
public class TimeRoutePredicateFactory extends AbstractRoutePredicateFactory<TimeRoutePredicateFactory.Config> {
    public static final String START_TIME = "startTime";
    public static final String END_TIME = "endTime";
    public static final String TIME_PATTERN = "timePattern";

    public TimeRoutePredicateFactory() {
        super(Config.class);
    }

    @Override
    public List<String> shortcutFieldOrder() {
        return Arrays.asList(START_TIME, END_TIME, TIME_PATTERN);
    }

    @Override
    public Predicate<ServerWebExchange> apply(Config config) {
        // 返回一个断言，用于判断请求是否命中
        return serverWebExchange -> {
            if(config.getStartTime()!=null && config.getEndTime()!=null&& config.getTimePattern()!=null){
                LocalTime startTime = stringToTime(config.getStartTime(), config.getTimePattern());
                LocalTime endTime = stringToTime(config.getEndTime(), config.getTimePattern());
                return LocalTime.now().isAfter(startTime)&&LocalTime.now().isBefore(endTime);
            }
            return false;
        };
        }

    @Data
    public static class Config {
        private String startTime;
        private String endTime;
        private String timePattern;
    }
    private LocalTime stringToTime(String time, String timePattern){
        return LocalTime.parse(time, DateTimeFormatter.ofPattern(timePattern));
    }
}
