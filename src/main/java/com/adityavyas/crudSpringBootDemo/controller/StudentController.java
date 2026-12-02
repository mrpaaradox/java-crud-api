package com.adityavyas.crudSpringBootDemo.controller;

import com.adityavyas.crudSpringBootDemo.dto.CreateStudentRequestDTO;
import com.adityavyas.crudSpringBootDemo.dto.CreateStudentResponseDTO;
import com.adityavyas.crudSpringBootDemo.dto.UpdateStudentRequestDTO;
import com.adityavyas.crudSpringBootDemo.dto.UpdateStudentResponseDTO;
import com.adityavyas.crudSpringBootDemo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    // create
    @PostMapping
    public ResponseEntity<CreateStudentResponseDTO> createStudent(
            @Valid @RequestBody CreateStudentRequestDTO createStudentRequestDTO){
        CreateStudentResponseDTO createdStudent = studentService.createStudent(createStudentRequestDTO);
        return  ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateStudentResponseDTO> getStudent (@PathVariable("id") Long id){
        CreateStudentResponseDTO studentResponse = studentService.getStudent(id);
        return  ResponseEntity.ok(studentResponse);
    }

    @GetMapping
    public ResponseEntity<List<CreateStudentResponseDTO>> getAllStudent(){
        List<CreateStudentResponseDTO> studentList = studentService.getAllStudent();

        return ResponseEntity.ok(studentList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateStudentResponseDTO> updateStudent (@PathVariable Long id, @RequestBody UpdateStudentRequestDTO studentRequest){
        UpdateStudentResponseDTO studentResponse = studentService.updateStudent(id, studentRequest);

        return  ResponseEntity.ok(studentResponse);
    }


    // delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> deleteStudentSoftly(@PathVariable Long id) {
        studentService.deleteStudentSoftly(id);

        return ResponseEntity.noContent().build();
    }

}
