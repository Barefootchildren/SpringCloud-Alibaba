package com.homework.util;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class RuleConstant {
    public static final String SAVE_PATH=System.getProperty("user.dir")+ File.separator+"sentinel"+File.separator+"rules";
    public static final Map<String,String> RULES_MAP;
    public static final String FLOW_RULE_PATH="flowRulePath";
    public static final String DEGRADE_RULE_PATH="degradeRulePath";
    public static final String AUTH_RULE_PATH="authRulePath";
    public static final String SYSTEM_RULE_PATH="systemRulePath";
    public static final String HOT_PARAM_PATH="hotParamPath";
    static {
        RULES_MAP=new HashMap<>();
        RULES_MAP.put(FLOW_RULE_PATH,SAVE_PATH+File.separator+"flow.json");
        RULES_MAP.put(DEGRADE_RULE_PATH,SAVE_PATH+File.separator+"degrade.json");
        RULES_MAP.put(AUTH_RULE_PATH,SAVE_PATH+File.separator+"authority.json");
        RULES_MAP.put(SYSTEM_RULE_PATH,SAVE_PATH+File.separator+"system.json");
        RULES_MAP.put(HOT_PARAM_PATH,SAVE_PATH+File.separator+"hotParam.json");
    }
}
