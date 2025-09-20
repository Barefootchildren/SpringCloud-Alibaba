package com.homework.controller;

import com.homework.entity.GeoCode;
import com.homework.service.FeignService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/webgis")
public class WebGisController {
    @Resource
    private FeignService service;

    @GetMapping
    public Object list(){
        return service.list();
    }
    @PostMapping
    public Object save(@RequestBody GeoCode geocode){
        return service.save(geocode);
    }
    @DeleteMapping("{id}")
    public Object delete(@PathVariable Integer id){
        return service.delete(id);
    }
    @PutMapping
    public Object update(@RequestBody GeoCode geoCode){
        return service.update(geoCode);
    }
    @GetMapping("{id}")
    public String getById(@PathVariable Integer id){
        return service.getById(id);
    }
}
