package com.example.yuanxuetong.controller; // 1. 第一行必须是 package

import com.example.yuanxuetong.Course; // 2. 接着是所有的 import
import com.example.yuanxuetong.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController // 3. 然后才是注解
@RequestMapping("/api/courses")
@CrossOrigin // 允许前端 Vue 跨域调用按钮
public class CourseController { // 4. 最后是真正的类定义

    @Autowired
    private CourseRepository courseRepository;

    @GetMapping("/all")
    public List<Course> getAll() {
        return courseRepository.findAll();
    }
}