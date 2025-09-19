package com.homework.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.homework.entity.GeoCode;
import com.homework.mapper.GeoCodeMapper;
import com.homework.service.GeoCodeService;
import org.springframework.stereotype.Service;

@Service
public class GeoCodeServiceImpl extends ServiceImpl<GeoCodeMapper, GeoCode> implements GeoCodeService {
}
