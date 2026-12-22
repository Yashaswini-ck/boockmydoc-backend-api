
package com.bookmydoc.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "doctors")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String specialty;

    @Column(nullable = false)
    private Double consultationFee;

    @Column(nullable = false)
    private Integer experienceYears;

    public Doctor() {
    }

    public Doctor(String name, String specialty,
                  Double consultationFee, Integer experienceYears) {
        this.name = name;
        this.specialty = specialty;
        this.consultationFee = consultationFee;
        this.experienceYears = experienceYears;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSpecialty() {
        return specialty;
    }

    public Double getConsultationFee() {
        return consultationFee;
    }

    public Integer getExperienceYears() {
        return experienceYears;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public void setConsultationFee(Double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public void setExperienceYears(Integer experienceYears) {
        this.experienceYears = experienceYears;
    }
}
