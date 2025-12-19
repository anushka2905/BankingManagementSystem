package com.example.paul.models;

import javax.persistence.*;

@Entity
public class ServiceType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serviceName;

    private int durationMinutes;

    public ServiceType() {}

    public ServiceType(String serviceName, int durationMinutes) {
        this.serviceName = serviceName;
        this.durationMinutes = durationMinutes;
    }

    public Long getId() {
        return id;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }
}
