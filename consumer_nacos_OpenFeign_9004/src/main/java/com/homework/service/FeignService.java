package com.homework.service;

import com.homework.entity.GeoCode;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(value = "provider-service-nacos",path = "/geocode")
public interface FeignService {
    @GetMapping
     Object list();
    @PostMapping
     Object save(@RequestBody GeoCode geocode);
    @DeleteMapping("/{id}")
     Object delete(@PathVariable Integer id);
    @PutMapping
     Object update(@RequestBody GeoCode geoCode);
    @GetMapping("/{id}")
     String getById(@PathVariable Integer id);
}
