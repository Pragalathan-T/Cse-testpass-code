package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Exam;
import com.examly.springapp.model.StudentExam;

@Repository
public interface StudentExamRepository extends JpaRepository<StudentExam,Long>{
     List<StudentExam> findByExamAndStudentUsernameAndStatusIn(Exam exam, String studentUsername, List<String> statusList);
}
