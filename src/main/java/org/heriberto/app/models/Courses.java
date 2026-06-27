package org.heriberto.app.models;

public class Courses {
    private Long id;
    private String name;
    private String description;
    private String instructor;
    private Double duration;


    public Courses() {
    }

    public Courses(Long id, String name, String description, String instructor, Double duration) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.instructor = instructor;
        this.duration = duration;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public Double getDuration() {
        return duration;
    }

    public void setDuration(Double duration) {
        this.duration = duration;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }
}
