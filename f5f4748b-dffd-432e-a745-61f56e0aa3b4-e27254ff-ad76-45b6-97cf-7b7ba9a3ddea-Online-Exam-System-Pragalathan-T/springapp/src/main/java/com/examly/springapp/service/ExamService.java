package com.examly.springapp.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Exam;
import com.examly.springapp.model.Question;
import com.examly.springapp.repository.ExamRepository;
import com.examly.springapp.repository.QuestionRepository;

@Service
public class ExamService {

    @Autowired
    private ExamRepository examRepository;

    @Autowired
    private QuestionRepository questionRepository; 
    public List<Exam> getExamsByTeacher(String teacherUsername) {
        return examRepository.findByCreatedBy(teacherUsername);
    }

    public Exam createExam(Exam examData)
    {

        examData.setCreatedAt(LocalDateTime.now());

        if(examData.getIsActive()==null)
        {
           examData.setIsActive(false);
        }

        if(examData.getDuration()<10 || examData.getDuration()>180)
          throw new IllegalArgumentException("Duration must be between 10 and 180 minutes..");
        
          return examRepository.save(examData);
    }
    public Question addQuestion(Long examId, Question question) {
           Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new IllegalArgumentException("Exam not found"));

            question.setExam(exam);

            return questionRepository.save(question);
    }

    public Exam setExamActiveStatus(Long examId, boolean active) {
        Exam exam = examRepository.findById(examId)
            .orElseThrow(() -> new IllegalArgumentException("Exam not found"));

        exam.setIsActive(active);

        return examRepository.save(exam);
   }
   
}
