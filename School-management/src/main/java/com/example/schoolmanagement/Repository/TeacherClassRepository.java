package com.example.schoolmanagement.Repository;

import com.example.schoolmanagement.Model.TeacherClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherClassRepository extends JpaRepository<TeacherClass,Integer> {
    TeacherClass getTeacherClassById(Integer id);
}
