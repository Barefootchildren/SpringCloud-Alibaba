package com.coder;

import com.alibaba.csp.sentinel.adapter.gateway.common.SentinelGatewayConstants;
import com.alibaba.csp.sentinel.adapter.gateway.common.api.ApiDefinition;
import com.alibaba.csp.sentinel.adapter.gateway.common.api.ApiPathPredicateItem;
import com.alibaba.csp.sentinel.adapter.gateway.common.api.ApiPredicateItem;
import com.alibaba.csp.sentinel.adapter.gateway.common.api.GatewayApiDefinitionManager;
import com.alibaba.csp.sentinel.adapter.gateway.common.rule.GatewayFlowRule;
import com.alibaba.csp.sentinel.adapter.gateway.common.rule.GatewayParamFlowItem;
import com.alibaba.csp.sentinel.adapter.gateway.common.rule.GatewayRuleManager;
import com.alibaba.csp.sentinel.adapter.gateway.sc.callback.GatewayCallbackManager;
import com.alibaba.csp.sentinel.slots.block.RuleConstant;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.server.ServerResponse;

import java.util.*;

@SpringBootApplication
public class GatewaySentinelApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewaySentinelApplication.class, args);
        initAPI_Group();
        initRules();
        //GatewayCallbackManager.setBlockHandler(new
        //        RedirectBlockRequestHandler("https://www.baidu.com"));
/*        GatewayCallbackManager.setBlockHandler(((serverWebExchange, throwable) ->{
            Map<String,Object> map=new HashMap<>();
            map.put("status", HttpStatus.TOO_MANY_REQUESTS);
            map.put("msg","请求过于频繁");
            return ServerResponse.status(HttpStatus.TOO_MANY_REQUESTS)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(BodyInserters.fromValue(map));
        }));*/
    }
        /**
     * 初始化API分组配置
     * <p>
     * 该方法用于配置网关的API分组规则，将指定路径模式的请求归类到相应的API分组中，
     * 以便进行统一的流量控制和管理。
     * </p>
     */
    public static void initAPI_Group(){
        // 创建API定义集合
        Set<ApiDefinition> definitions = new HashSet<>();

        // 定义consumer_group API分组，匹配精确路径/consumer/webgis
        ApiDefinition api1 = new ApiDefinition("consumer_group")
                .setPredicateItems(new HashSet<ApiPredicateItem>(){{
                    add(new ApiPathPredicateItem().setPattern("/consumer/webgis")
                            .setMatchStrategy(SentinelGatewayConstants.PARAM_MATCH_STRATEGY_EXACT));
                }});
        definitions.add(api1);

        // 加载API定义到网关管理器
        GatewayApiDefinitionManager.loadApiDefinitions(definitions);
    }
    public static void initRules() {
        // 创建一个规则集合，用来存放多个网关限流规则
        HashSet<GatewayFlowRule> rules = new HashSet<>();

        // 创建一条网关限流规则
        GatewayFlowRule rule = new GatewayFlowRule();

        // 设置资源模式，这里用自定义 API 分组名来作为限流的资源
        // SentinelGatewayConstants.RESOURCE_MODE_CUSTOM_API_NAME = 1
        rule.setResourceMode(SentinelGatewayConstants.RESOURCE_MODE_CUSTOM_API_NAME);

        // 设置要限流的资源名，这里是 "consumer_group"
        // 这个名字要和你在 API 分组里定义的分组名一致
        rule.setResource("consumer_group");

        // 设置限流的指标类型，这里是 QPS（每秒请求数）
        rule.setGrade(RuleConstant.FLOW_GRADE_QPS);

        // 设置限流阈值，这里是 5，表示每秒最多允许 5 个请求
        rule.setCount(5);

        // 设置统计时间窗口，单位是秒，这里是 1 秒
        rule.setIntervalSec(1);

        // 设置流控行为，这里是默认的“快速失败”
        // RuleConstant.CONTROL_BEHAVIOR_DEFAULT = 0
        rule.setControlBehavior(RuleConstant.CONTROL_BEHAVIOR_DEFAULT);

        // 设置突发流量（匀速排队时允许的额外请求数）
        // 这里设置成 5，表示最多允许瞬时突发 5 个请求
        rule.setBurst(5);

        // 定义一个参数限流项（根据请求的某个参数来限流）
        GatewayParamFlowItem paramFlowItem = new GatewayParamFlowItem();

        // 设置要解析的字段名，这里写 "token"
        paramFlowItem.setFieldName("token");

        // 设置参数解析策略，这里是按客户端 IP 来解析
        // SentinelGatewayConstants.PARAM_PARSE_STRATEGY_CLIENT_IP = 0
        paramFlowItem.setParseStrategy(SentinelGatewayConstants.PARAM_PARSE_STRATEGY_CLIENT_IP);

        // 设置匹配策略，这里是精确匹配
        // SentinelGatewayConstants.PARAM_MATCH_STRATEGY_EXACT = 0
        paramFlowItem.setMatchStrategy(SentinelGatewayConstants.PARAM_MATCH_STRATEGY_EXACT);

        // 设置要匹配的值，这里是 "127.0.0.1"
        // 意味着：只有当请求来源 IP 是 127.0.0.1 时，这条限流规则才会生效
        paramFlowItem.setPattern("127.0.0.1");

        // 把参数限流项绑定到规则上
        rule.setParamItem(paramFlowItem);

        // 把规则加到集合里
        rules.add(rule);

        // 把规则加载到 Sentinel 网关的规则管理器中，让它生效
        GatewayRuleManager.loadRules(rules);
    }

}
