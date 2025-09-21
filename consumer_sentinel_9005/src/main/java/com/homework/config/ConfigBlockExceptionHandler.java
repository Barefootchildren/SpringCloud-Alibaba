package com.homework.config;

import com.alibaba.csp.sentinel.adapter.spring.webmvc.callback.BlockExceptionHandler;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.alibaba.csp.sentinel.slots.block.authority.AuthorityException;
import com.alibaba.csp.sentinel.slots.block.degrade.DegradeException;
import com.alibaba.csp.sentinel.slots.block.flow.FlowException;
import com.alibaba.csp.sentinel.slots.block.flow.param.ParamFlowException;
import com.alibaba.csp.sentinel.slots.system.SystemBlockException;
import com.alibaba.fastjson.JSON;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.PrintWriter;
@Component
public class ConfigBlockExceptionHandler implements BlockExceptionHandler {

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, BlockException e) throws Exception {
        response.setStatus(429);
        response.setContentType("application/json;charset=utf-8");
        PrintWriter writer = response.getWriter();
        StringBuffer sbf=new StringBuffer("sentinel控制--");
        Result result=null;
        if(e instanceof FlowException){
            sbf.append("限流异常");
            result=new Result(429,sbf.toString());
        } else if (e instanceof ParamFlowException) {
            sbf.append("热点参数限流异常");
            result=new Result(429,sbf.toString());
        } else if (e instanceof DegradeException) {
            sbf.append("降级异常");
            result=new Result(429,sbf.toString());
        }else if(e instanceof AuthorityException){
            sbf.append("授权异常");
            result=new Result(429,sbf.toString());
        } else if (e instanceof SystemBlockException) {
            sbf.append("系统负载异常");
            result=new Result(429,sbf.toString());
        }
        writer.print(JSON.toJSONString(result));
        writer.flush();
        writer.close();
    }
}
