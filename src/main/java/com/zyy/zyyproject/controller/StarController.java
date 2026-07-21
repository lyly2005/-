package com.zyy.zyyproject.controller;

import com.zyy.zyyproject.pojo.Star;
import com.zyy.zyyproject.service.StarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/star")
public class StarController {
    @Autowired
    private StarService starService;

    // http://localhost:8080/star/getName
    @GetMapping("/getName")
    public String getName() {
        String name = starService.getName();
        return name;
    }

    @GetMapping("/{id}")
    public String getNameById(@PathVariable Integer id) {
        String name = starService.getNameById(id);
        return name;
    }

    @GetMapping("/deleteById")
    public String deleteById(@RequestParam("id") int id) {
        String result = starService.deleteById(id);
        return result;
    }

    @PostMapping("/add")
    public String add(Star star) {
        String result = starService.add(star);
        return result;
    }

    @PostMapping("/updateById")
    public String updateByid(Star star) {


        String result = starService.updateByid(star);
        return result;
    }

    @GetMapping("/getAllStar")
    public List<Star> getAllStar(){
        List<Star> stars = starService.getAllStar();
        System.out.println(stars.toString());
        return stars;
    }
}
