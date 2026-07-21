package com.zyy.zyyproject.service.impl;

import com.zyy.zyyproject.mapper.StarMapper;
import com.zyy.zyyproject.pojo.Star;
import com.zyy.zyyproject.service.StarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StarServiceImpl implements StarService {
    @Autowired
    private StarMapper starMapper;

    @Override
    public String getName() {
        //获取id为12的明星的姓名
        String name = starMapper.getName();
        return name;
    }

    @Override
    public String getNameById(int id) {
        String name = starMapper.getNameById(id);
        return name;

    }


    @Override
    public String deleteById(int id){
        int result=starMapper.deleteById(id);
        if (result>0){
            return "删除成功";
        }else {
            return "删除失败";
        }
    }
    @Override
    public  String add(Star star){
        int result = starMapper.add(star);
        if(result>0){
            return "新增成功";

        }else {
            return "新增失败";
        }

    }
    @Override
    public  String updateById(Star star){
        int result=starMapper.updateById(star);
        if (result>0){
            return  "修改成功";
        }else {
            return "修改失败";
        }
    }

    @Override
    public String updateByid(Star star) {
        return null;
    }

    @Override
    public List<Star> getAllStar() {
        return starMapper.getAllStar();
    }
}
