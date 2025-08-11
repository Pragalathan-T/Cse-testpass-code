package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Question {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long questionId;

    @ManyToOne
    @JoinColumn(name="examId",nullable=false)
    private Exam exam;

    @Column(nullable=false,length=500)
    private String questionText;

    @Column(nullable=false,length=200)
    private String optionA;

    @Column(nullable=false,length=200)
    private String optionB;

    @Column(nullable=false,length=200)
    private String optionC;

    @Column(nullable=false,length=200)
    private String optionD;

    @Column(nullable=false,length=1)
    @Pattern(regexp ="[ABCD]",message="Correct option must be one of A,B,C,or D")
    private String correctOption;

    @Min(1)
    @Max(10)
    @Column(nullable=false)
    private Integer marks;
}
