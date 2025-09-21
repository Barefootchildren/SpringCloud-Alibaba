package com.homework.util;

import com.alibaba.csp.sentinel.command.handler.ModifyParamFlowRulesCommandHandler;
import com.alibaba.csp.sentinel.datasource.FileRefreshableDataSource;
import com.alibaba.csp.sentinel.datasource.FileWritableDataSource;
import com.alibaba.csp.sentinel.datasource.ReadableDataSource;
import com.alibaba.csp.sentinel.datasource.WritableDataSource;
import com.alibaba.csp.sentinel.init.InitFunc;
import com.alibaba.csp.sentinel.slots.block.authority.AuthorityRule;
import com.alibaba.csp.sentinel.slots.block.authority.AuthorityRuleManager;
import com.alibaba.csp.sentinel.slots.block.degrade.DegradeRule;
import com.alibaba.csp.sentinel.slots.block.degrade.DegradeRuleManager;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRule;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRuleManager;
import com.alibaba.csp.sentinel.slots.block.flow.param.ParamFlowRule;
import com.alibaba.csp.sentinel.slots.block.flow.param.ParamFlowRuleManager;
import com.alibaba.csp.sentinel.slots.system.SystemRule;
import com.alibaba.csp.sentinel.slots.system.SystemRuleManager;
import com.alibaba.csp.sentinel.transport.util.WritableDataSourceRegistry;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;

import java.io.FileNotFoundException;
import java.util.List;

public class FileDataSourceInit implements InitFunc {
    @Override
    public void init() throws Exception {
        FileUtils.mkdir(RuleConstant.SAVE_PATH);
        FileUtils.createFiles(RuleConstant.RULES_MAP);
        dealDegradeRules();
        dealAuthRules();
        dealFlowRules();
        dealSystemRules();
        dealHotParamFlowRules();
    }
    private void dealFlowRules() throws FileNotFoundException {
        String flowRulePath = RuleConstant.RULES_MAP.get(RuleConstant.FLOW_RULE_PATH);

        // 创建可读数据源，从文件中读取规则
        ReadableDataSource<String, List<FlowRule>> ds =
                new FileRefreshableDataSource<>(
                        flowRulePath,
                        source -> JSON.parseObject(source, new TypeReference<>() {})
                );

        // 将可读数据源注册到 FlowRuleManager
        FlowRuleManager.register2Property(ds.getProperty());

        // 创建可写数据源，用于将规则写回文件
        WritableDataSource<List<FlowRule>> wds =
                new FileWritableDataSource<>(flowRulePath, this::encodeJson);

        // 将可写数据源注册到 transport 模块的 WritableDataSourceRegistry
        // 当控制台推送规则时，Sentinel 会更新内存并写入文件
        WritableDataSourceRegistry.registerFlowDataSource(wds);
    }
    private void dealDegradeRules() throws FileNotFoundException {
        String degradeRulePath = RuleConstant.RULES_MAP.get(RuleConstant.DEGRADE_RULE_PATH);

        // 创建可读数据源，从文件中读取规则
        ReadableDataSource<String, List<DegradeRule>> ds =
                new FileRefreshableDataSource<>(
                        degradeRulePath,
                        source -> JSON.parseObject(source, new TypeReference<>() {})
                );

        // 将可读数据源注册到 FlowRuleManager
        DegradeRuleManager.register2Property(ds.getProperty());

        // 创建可写数据源，用于将规则写回文件
        WritableDataSource<List<DegradeRule>> wds =
                new FileWritableDataSource<>(degradeRulePath, this::encodeJson);

        // 将可写数据源注册到 transport 模块的 WritableDataSourceRegistry
        // 当控制台推送规则时，Sentinel 会更新内存并写入文件
        WritableDataSourceRegistry.registerDegradeDataSource(wds);
    }
    private void dealHotParamFlowRules() throws FileNotFoundException {
        String hotParamRulePath = RuleConstant.RULES_MAP.get(RuleConstant.HOT_PARAM_PATH);

        // 创建可读数据源，从文件中读取规则
        ReadableDataSource<String, List<ParamFlowRule>> ds =
                new FileRefreshableDataSource<>(
                        hotParamRulePath,
                        source -> JSON.parseObject(source, new TypeReference<>() {})
                );

        // 将可读数据源注册到 FlowRuleManager
        ParamFlowRuleManager.register2Property(ds.getProperty());

        // 创建可写数据源，用于将规则写回文件
        WritableDataSource<List<ParamFlowRule>> wds =
                new FileWritableDataSource<>(hotParamRulePath, this::encodeJson);

        // 将可写数据源注册到 transport 模块的 WritableDataSourceRegistry
        // 当控制台推送规则时，Sentinel 会更新内存并写入文件
        ModifyParamFlowRulesCommandHandler.setWritableDataSource(wds);
    }
    private void dealSystemRules() throws FileNotFoundException {
        String systemRulePath = RuleConstant.RULES_MAP.get(RuleConstant.SYSTEM_RULE_PATH);

        // 创建可读数据源，从文件中读取规则
        ReadableDataSource<String, List<SystemRule>> ds =
                new FileRefreshableDataSource<>(
                        systemRulePath,
                        source -> JSON.parseObject(source, new TypeReference<>() {})
                );

        // 将可读数据源注册到 FlowRuleManager
        SystemRuleManager.register2Property(ds.getProperty());

        // 创建可写数据源，用于将规则写回文件
        WritableDataSource<List<SystemRule>> wds =
                new FileWritableDataSource<>(systemRulePath, this::encodeJson);

        // 将可写数据源注册到 transport 模块的 WritableDataSourceRegistry
        // 当控制台推送规则时，Sentinel 会更新内存并写入文件
        WritableDataSourceRegistry.registerSystemDataSource(wds);
    }
    private void dealAuthRules() throws FileNotFoundException {
        String authRulePath = RuleConstant.RULES_MAP.get(RuleConstant.AUTH_RULE_PATH);

        // 创建可读数据源，从文件中读取规则
        ReadableDataSource<String, List<AuthorityRule>> ds =
                new FileRefreshableDataSource<>(
                        authRulePath,
                        source -> JSON.parseObject(source, new TypeReference<>() {})
                );

        // 将可读数据源注册到 FlowRuleManager
        AuthorityRuleManager.register2Property(ds.getProperty());

        // 创建可写数据源，用于将规则写回文件
        WritableDataSource<List<AuthorityRule>> wds =
                new FileWritableDataSource<>(authRulePath, this::encodeJson);

        // 将可写数据源注册到 transport 模块的 WritableDataSourceRegistry
        // 当控制台推送规则时，Sentinel 会更新内存并写入文件
        WritableDataSourceRegistry.registerAuthorityDataSource(wds);
    }
    private <T> String encodeJson(T t) {
        return JSON.toJSONString(t);
    }

}
