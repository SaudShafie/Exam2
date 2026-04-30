package org.example.schoolmanagement.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.schoolmanagement.ApiResponse.ApiResponse;
import org.example.schoolmanagement.Model.Student;
import org.example.schoolmanagement.Model.Teacher;
import org.example.schoolmanagement.Service.TeacherService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/school/teachers")
public class TeacherController {
    private final TeacherService teacherService;
    @GetMapping("/get-teachers")
    public ResponseEntity<?> getTeacher() {
        if (teacherService.getTeachers().isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("There is no teachers!!"));
        }
        return ResponseEntity.status(200).body(teacherService.getTeachers());
    }
    @PostMapping("/add-teacher")
    public ResponseEntity<?> addTeacher(@RequestBody @Valid Teacher teacher, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        teacherService.addTeacher(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("New teacher added"));
    }
    @PutMapping("/update-teacher/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable String id,@RequestBody @Valid Teacher teacher, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if(teacherService.updateTeacher(id,teacher)) {
            return ResponseEntity.status(200).body(new ApiResponse("Teacher has been updated"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("No Teacher with this Id"));

    }
    @DeleteMapping("/delete-teacher/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable String id){

        if(teacherService.deleteTeacher(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("Teacher has been deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("No Teacher with this Id"));

    }
    @GetMapping("/get-teacher-by-id/{id}")
    public ResponseEntity<?> getTeacherById(@PathVariable String id){
        Teacher teacher=teacherService.SearchById(id);
        if (teacher==null){
            return ResponseEntity.status(400).body(new ApiResponse("No Teacher with this Id"));
        }
        return ResponseEntity.status(200).body(teacher);
    }
    @GetMapping("/get-teachers-by-salary/{salary}")
    public ResponseEntity<?> getTeacherBySalary(@PathVariable double salary){
        ArrayList<Teacher> teachers=teacherService.salaryIsOrEquale(salary);
        if (teachers.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No Teacher has this salary or above!!!"));
        }
        return ResponseEntity.status(200).body(teachers);
    }

}
