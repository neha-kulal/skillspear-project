package com.skillsphere.skillsphere.model;

public class Course {

    private int id;
    private String title;
    private String description;
    private String duration;
    private String image;
    private int progress;
    private String videoUrl;

    public Course(int id,
                  String title,
                  String description,
                  String duration,
                  String image,
                  String videoUrl) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.duration = duration;
        this.image = image;
        this.videoUrl = videoUrl;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getDuration() {
        return duration;
    }

    public String getImage() {
        return image;
    }

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

    public String getVideoUrl() {
        return videoUrl;
    }
}