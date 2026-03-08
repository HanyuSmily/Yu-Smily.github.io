package com.example.yuanxuetong; // 如果不建包，就把 .entity 删掉

import jakarta.persistence.*;
import lombok.Data; // 宝贝如果你装了 Lombok 插件可以用这个，没装就手动生成 Getter/Setter

@Entity
@Table(name = "courses")
@Data
public class Course {
    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;       // 课程名
    private String description; // 简介
    private String teacherName; // 老师
    private String coverUrl;    // 封面图
    private Double price;       // 价格
    private String videoUrl;// 视频地址
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getTeacherName() { return teacherName; }
    public String getCoverUrl() { return coverUrl; }
    public Double getPrice() { return price; }
}