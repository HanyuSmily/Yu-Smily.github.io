package com.example.yuanxuetong;

import com.example.yuanxuetong.Course; // 确保导包正确
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // 继承了 JpaRepository，我们就拥有了 findAll() 等所有神技！
}