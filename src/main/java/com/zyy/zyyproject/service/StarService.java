package com.zyy.zyyproject.service;

import com.zyy.zyyproject.pojo.Star;

import java.util.List;

public interface StarService {
    String getName();

    String getNameById(int id);

    String deleteById(int id);

    String add(Star star);

    String updateById(Star star);

    String updateByid(Star star);

    List<Star> getAllStar();
}
