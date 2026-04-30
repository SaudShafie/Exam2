package org.example.schoolmanagement.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.schoolmanagement.ApiResponse.ApiResponse;
import org.example.schoolmanagement.Model.Student;
import org.example.schoolmanagement.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/school/students")
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/get-students")
    public ResponseEntity<?> getStudent() {
        if (studentService.getStudents().isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("There is no students!!"));
        }
        return ResponseEntity.status(200).body(studentService.getStudents());
    }
    @PostMapping("/add-student")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("New student added"));
    }
    @PutMapping("/update-student/{id}")
public ResponseEntity<?> updateStudent(@PathVariable String id,@RequestBody @Valid Student student, Errors errors){
    if (errors.hasErrors()){
        return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
    }
    if(studentService.updateStudent(id,student)) {
        return ResponseEntity.status(200).body(new ApiResponse("Student has been updated"));
    }
    return ResponseEntity.status(400).body(new ApiResponse("No student with this Id"));

}
    @DeleteMapping("/delete-student/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id){

        if(studentService.deleteStudent(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("Student has been deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("No student with this Id"));

    }
    @GetMapping("/get-student-by-name/{name}")
    public ResponseEntity<?> getStudentByName(@PathVariable String name){
Student student=studentService.searchByName(name);
        if(student==null) {
            return ResponseEntity.status(400).body(new ApiResponse("No student with this Name"));

        }
        return ResponseEntity.status(200).body(student);

    }
    @GetMapping("/get-students-by-major/{major}")
    public ResponseEntity<?> getStudentsByMajor(@PathVariable String major){
        ArrayList<Student> students=studentService.searchByMajor(major);
        if(students==null) {
            return ResponseEntity.status(400).body(new ApiResponse("No student with this major found"));

        }
        return ResponseEntity.status(200).body(students);

    }


}
