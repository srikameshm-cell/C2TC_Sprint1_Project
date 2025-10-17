package com.tnsif.certificationservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Certification {

    @Id
    @Column(name = "C_id")
    private int c_id;

    @Column(name = "C_name")
    private String c_name;

    @Column(name = "Provider")
    private String provider;

    @Column(name = "Duration")
    private String duration;

    @Column(name = "Level")
    private String level;

    @Column(name = "Cost")
    private double cost;

    public Certification() {
        super();
    }

    public Certification(int c_id, String c_name, String provider, String duration, String level, double cost) {
        super();
        this.c_id = c_id;
        this.c_name = c_name;
        this.provider = provider;
        this.duration = duration;
        this.level = level;
        this.cost = cost;
    }

    public int getC_id() {
        return c_id;
    }

    public void setC_id(int c_id) {
        this.c_id = c_id;
    }

    public String getC_name() {
        return c_name;
    }

    public void setC_name(String c_name) {
        this.c_name = c_name;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "Certification [c_id=" + c_id + ", c_name=" + c_name + ", provider=" + provider +
                ", duration=" + duration + ", level=" + level + ", cost=" + cost + "]";
    }
}
