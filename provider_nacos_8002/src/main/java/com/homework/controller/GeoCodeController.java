package com.homework.controller;

import com.homework.entity.GeoCode;
import com.homework.service.GeoCodeService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/geocode")
public class GeoCodeController {
    @Resource
    private GeoCodeService service;
    @Value("${server.port}")
    private String port;

    @GetMapping
    public Object list() throws InterruptedException {
        //Thread.sleep(4000);
        return service.list();
    }

    @PostMapping
    public Object save(@RequestBody GeoCode geocode) {
        return service.save(geocode);
    }

    @PutMapping
    public Object update(@RequestBody GeoCode geoCode) {
        return service.updateById(geoCode);
    }

    @DeleteMapping("{id}")
    public Object delete(@PathVariable Integer id) {
        return service.removeById(id);
    }
    @GetMapping("{id}")
    public String getById(@PathVariable Integer id) {
        //int[] a=new int[10];
        //a[10]=1;
        return service.getById(id)+" from port:"+port;
    }
}
