package com.homework.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.util.Enumeration;

@RestController
@RequestMapping("filter")
public class FilterTestController {
    @GetMapping("response")
    public String response(HttpServletResponse response){
        response.addHeader("X-Request-Id","123");
        String id = response.getHeader("X-Request-Id");
        String color = response.getHeader("X-Response-Color");
        return id+color;
    }
  @GetMapping("requestParam")
  public String request(@RequestParam String color){
      return color;
  }
    @GetMapping("header")
    public String header(@RequestHeader("X-Request-Id") String requestId){
        return requestId;
    }
    @GetMapping("headers")
    public String headers(HttpServletRequest request){
        StringBuilder stringBuilder = new StringBuilder();
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()){
            String headerName = headerNames.nextElement();
            Enumeration<String> values = request.getHeaders(headerName);
            while (values.hasMoreElements()){
                stringBuilder.append(headerName).append(":").append(values.nextElement()).append("<br>");
            }
        }
        return stringBuilder.toString();
    }
}
