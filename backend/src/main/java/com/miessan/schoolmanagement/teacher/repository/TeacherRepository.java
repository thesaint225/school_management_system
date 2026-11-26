package com.miessan.schoolmanagement.teacher.repository;

import com.miessan.schoolmanagement.teacher.entity.Teacher;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    Optional<Teacher> findByTeacherNumber(String teacherNumber);
    List<Teacher> findByDepartment(String department);
}
