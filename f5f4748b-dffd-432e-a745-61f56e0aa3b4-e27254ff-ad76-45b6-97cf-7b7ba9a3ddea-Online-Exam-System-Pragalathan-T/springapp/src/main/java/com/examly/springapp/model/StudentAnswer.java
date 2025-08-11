package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class StudentAnswer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long answerId;

    @ManyToOne
    @JoinColumn(name="student_exam_id",nullable=false)
    private StudentExam studentExam;

    @ManyToOne
    @JoinColumn(name="question_id",nullable=false)
    private Question question;

    @Column(nullable=false,length=1)
    @Pattern(regexp = "[ABCD]",message="Selected option must be one of A,B,C,or D")
    private String selectedOption;

    @Column(nullable=false)
    private Boolean isCorrect;
   
}
