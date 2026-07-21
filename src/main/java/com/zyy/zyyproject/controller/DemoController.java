package com.zyy.zyyproject.controller;
import com.zyy.zyyproject.service.DemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class DemoController {

    //方法级别的注解
    //@RequestMapping（get/post）
    //格式  @RequestMapping（value=“请求地址”，method=“请求方式”）
    @Autowired
    private DemoService demoService;


    @GetMapping("/getName")
    public String getName(){
        String name = demoService.getName();
        return name;
    }





    @RequestMapping (value="/demo",method = RequestMethod.GET)
    public String demo(){
        return "这是使用@RequestMapping注解处理的get请求";
    }

    @GetMapping("/demo1")
    public String demo1 (){
        return "这里是使用的@GetMapping来处理的get请求";
    }

    @GetMapping("/demo2/{name}/{age}")
    public String demo2(@PathVariable("name") String name, @PathVariable("age") int age){
        return "这里处理的带参数的get请求，接收到的参数name:"+name+"age:"+age;
    }
    @GetMapping("/demo3")
    public String demo3(@RequestParam("username") String username ,@RequestParam("password") String password){
        return "用户名为："+username+",密码为："+password;
    }
    @PostMapping("/hello")
    public String hello(){
        return "这里处理的是无参数的post请求";
    }
    @PostMapping("/hello1")
    public String hello1(@RequestParam("username") String username,@RequestParam("password")String password){
        return "用户名为："+username+",密码为："+password;

    }





















}
