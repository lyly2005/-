package com.zyy.zyyproject.mapper;

import com.zyy.zyyproject.pojo.Star;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StarMapper {
// 实现获取id为12的明星的姓名
    @Select("select name from star where id=12")
    String getName();
    @Select("select name from star where id=#{id}")
    String getNameById(int id);

    @Delete("delete from star where id=#{id}")
    int deleteById(int id);
    @Insert("insert into star value(null,#{name},#{sex},#{age},#{addr})")
    int add(Star star);
@Update("update star set name=#{name},sex=#{sex},age=#{age},addr=#{addr} where id=#{id}")
    int updateById(Star star);
@Select("select *from star")
List<Star> getAllStar();
}
