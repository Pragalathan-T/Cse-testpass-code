package com.examly.springapp.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Exam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long examId;

    @Column(nullable=false,length=100)
    private String title;

    @Column(length=500)
    private String description;

    @Column(nullable=false)
    @Min(10)
    @Max(180)
    private Integer duration;

    @Column(nullable=false)
    private String createdBy;

    @Column(nullable=false)
    private LocalDateTime createdAt;

    @Column(nullable=false)
    private Boolean isActive;
   
}
