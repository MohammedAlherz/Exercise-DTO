package com.example.schoolmanagement.Service;

import com.example.schoolmanagement.Api.ApiException;
import com.example.schoolmanagement.Model.TeacherClass;
import com.example.schoolmanagement.Repository.TeacherClassRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherClassService {
    private final TeacherClassRepository teacherClassRepository;

    public List<TeacherClass> getAllTeachers() {
        return teacherClassRepository.findAll();
    }

    public void addTeacher(TeacherClass teacherClass) {
        teacherClassRepository.save(teacherClass);
    }

    public void updateTeacher(Integer id, TeacherClass teacherClass){
        TeacherClass oldTeacher = teacherClassRepository.getTeacherClassById(id);

        if(oldTeacher == null){
            throw new RuntimeException("Teacher not found");
        }
        oldTeacher.setName(teacherClass.getName());
        oldTeacher.setAge(teacherClass.getAge());
        oldTeacher.setEmail(teacherClass.getEmail());
        oldTeacher.setSalary(teacherClass.getSalary());

        teacherClassRepository.save(oldTeacher);
    }

    public void deleteTeacher(Integer id) {
        TeacherClass teacher = teacherClassRepository.getTeacherClassById(id);

        if(teacher == null){
            throw new ApiException("Teacher not found");
        }

        teacherClassRepository.delete(teacher);
    }

    public TeacherClass getTeacherInfo(Integer id) {
        TeacherClass teacher = teacherClassRepository.getTeacherClassById(id);
        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }
        return teacher;
    }
}
