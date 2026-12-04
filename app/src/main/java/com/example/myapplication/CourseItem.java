package com.example.myapplication;

public class CourseItem {
    private int id;
    private String title;
    private String code;
    private String category;
    private String description;
    private String instructor;

    public CourseItem() {
    }

    public CourseItem(int id, String title, String code, String category, String description, String instructor) {
        this.id = id;
        this.title = title;
        this.code = code;
        this.category = category;
        this.description = description;
        this.instructor = instructor;
    }

    public CourseItem(String title, String code, String category, String description, String instructor) {
        this.title = title;
        this.code = code;
        this.category = category;
        this.description = description;
        this.instructor = instructor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }
}
