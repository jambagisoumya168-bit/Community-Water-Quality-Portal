package com.example.WaterQuality;

public class Complaint {

    private int id;
    private String name;
    private String location;
    private String problem;
    private String status;

    public Complaint() {
    }

    public Complaint(int id, String name, String location, String problem, String status) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.problem = problem;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getProblem() {
        return problem;
    }

    public void setProblem(String problem) {
        this.problem = problem;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}