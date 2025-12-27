package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Grievance {

    @Id
    private Long grievanceId;
    private String title;
    private String description;
    private String priority;

    @ManyToOne
    private User complainant;

    @ManyToOne
    private GrievanceCategory grievanceCategory;
}
