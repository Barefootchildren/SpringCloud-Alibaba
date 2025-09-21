package com.homework;

import com.alibaba.csp.sentinel.slots.block.RuleConstant;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRule;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRuleManager;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
@EnableFeignClients
public class ConsumerSentinelNacos9006Application {

    public static void main(String[] args) {
        SpringApplication.run(ConsumerSentinelNacos9006Application.class, args);
        //initFlowQpsRule();
    }
        /**
     * 初始化流量控制QPS规则
     * 该函数配置并加载一个基于QPS的流量控制规则，限制每秒请求量为1
     * 无参数
     * 无返回值
     */
    private static void initFlowQpsRule(){
        // 创建流控规则列表
        List<FlowRule> rules = new ArrayList<>();
        FlowRule qps = new FlowRule("qps");
        qps.setCount(1);
        qps.setGrade(RuleConstant.FLOW_GRADE_QPS);
        qps.setLimitApp("default");
        rules.add(qps);
        // 加载流控规则
        FlowRuleManager.loadRules(rules);
    }

}
