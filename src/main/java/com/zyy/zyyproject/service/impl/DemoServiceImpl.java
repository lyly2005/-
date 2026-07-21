package com.zyy.zyyproject.service.impl;

import com.zyy.zyyproject.service.DemoService;
import org.springframework.stereotype.Service;

@Service
public class DemoServiceImpl implements DemoService {
    @Override
    public String getName(){
        return "中医药";
    }



}
