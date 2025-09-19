package com.homework.controller;

import com.homework.entity.GeoCode;
import com.homework.service.GeoCodeService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/geocode")
public class GeoCodeController {
    @Resource
    private GeoCodeService service;

    @GetMapping("/list")
    public Object list() {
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
    public Object getById(@PathVariable Integer id) {
        return service.getById(id);
    }
}
