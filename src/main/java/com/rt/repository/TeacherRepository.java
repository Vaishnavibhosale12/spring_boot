package com.rt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.rt.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Integer> {
}