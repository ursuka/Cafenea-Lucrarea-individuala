package com.example.lucrareindivisuala;

import java.io.Serializable;


public class Student implements Serializable {
    private int id;
    private String name;
    private String faculty;
    private int course;
    private String birthDate;
    private String courseTime;
    private boolean isScholar;
    private boolean isActive;
    private String imagePath;

    public Student() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getFaculty() { return faculty; }
    public void setFaculty(String faculty) { this.faculty = faculty; }

    public int getCourse() { return course; }
    public void setCourse(int course) { this.course = course; }

    public String getBirthDate() { return birthDate; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }

    public String getCourseTime() { return courseTime; }
    public void setCourseTime(String courseTime) { this.courseTime = courseTime; }

    public boolean isScholar() { return isScholar; }
    public void setScholar(boolean scholar) { isScholar = scholar; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
}