package com.example.schoolmanagement.Controller;

import com.example.schoolmanagement.Api.ApiResponse;
import com.example.schoolmanagement.Model.TeacherClass;
import com.example.schoolmanagement.Service.TeacherClassService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teacher-class")
@RequiredArgsConstructor
public class TeacherClassController {
    private final TeacherClassService teacherClassService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllTeachers(){
        return ResponseEntity.status(200).body(teacherClassService.getAllTeachers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTeacher(@RequestBody TeacherClass teacherClass) {
        teacherClassService.addTeacher(teacherClass);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable Integer id, @RequestBody TeacherClass teacherClass) {
        teacherClassService.updateTeacher(id, teacherClass);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable Integer id) {
        teacherClassService.deleteTeacher(id);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher deleted successfully"));
    }

    @GetMapping("/get-info-teacher/{id}")
    public ResponseEntity<?> getTeacherInfo(@PathVariable Integer id) {
        return ResponseEntity.status(200).body(teacherClassService.getTeacherInfo(id));
    }
}
