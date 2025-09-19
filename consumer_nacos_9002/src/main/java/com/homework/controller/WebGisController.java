package com.homework.controller;

import com.homework.entity.GeoCode;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/webgis")
public class WebGisController {
    @Resource
    private RestTemplate restTemplate;
    private static final String URL="http://provider-service-nacos/geocode";

    @GetMapping
    public Object list(){
        return restTemplate.getForObject(URL,Object.class);
    }
    @PostMapping
    public Object save(@RequestBody GeoCode geocode){
        return restTemplate.postForObject(URL,geocode,Object.class);
    }
    @DeleteMapping("{id}")
    public Object delete(@PathVariable Integer id){
        restTemplate.delete(URL+"/"+id);
        return true;
    }
    @PutMapping
    public Object update(@RequestBody GeoCode geoCode){
        restTemplate.put(URL,geoCode);
        return true;
    }
    @GetMapping("{id}")
    public String getById(@PathVariable Integer id){
        return restTemplate.getForObject(URL+"/"+id,String.class);
    }
}
