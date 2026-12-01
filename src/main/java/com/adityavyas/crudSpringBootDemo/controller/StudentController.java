package com.adityavyas.crudSpringBootDemo.controller;

import com.adityavyas.crudSpringBootDemo.dto.CreateStudentRequestDTO;
import com.adityavyas.crudSpringBootDemo.dto.CreateStudentResponseDTO;
import com.adityavyas.crudSpringBootDemo.dto.UpdateStudentRequestDTO;
import com.adityavyas.crudSpringBootDemo.dto.UpdateStudentResponseDTO;
import com.adityavyas.crudSpringBootDemo.entity.Student;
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
    @PostMapping("/create")
    public ResponseEntity<CreateStudentResponseDTO> createStudent(
            @Valid @RequestBody CreateStudentRequestDTO createStudentRequestDTO){
        CreateStudentResponseDTO createdStudent = studentService.createStudent(createStudentRequestDTO);
        return  ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent);
    }

    @GetMapping("/get")
    public ResponseEntity<CreateStudentResponseDTO> getStudent (@RequestParam Long id){
        CreateStudentResponseDTO studentResponse = studentService.getStudent(id);

        if(studentResponse == null){
            return ResponseEntity.notFound().build();
        }

        return  ResponseEntity.ok(studentResponse);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<CreateStudentResponseDTO>> getAllStudent(){
        List<CreateStudentResponseDTO> studentList = studentService.getAllStudent();

        if(studentList.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentList);
    }

    @PutMapping("/update")
    public ResponseEntity<UpdateStudentResponseDTO> updateStudent (@RequestParam Long id, @RequestBody UpdateStudentRequestDTO studentRequest){
        UpdateStudentResponseDTO studentResponse = studentService.updateStudent(id, studentRequest);

        if(studentResponse == null){
            return ResponseEntity.notFound().build();
        }

        return  ResponseEntity.ok(studentResponse);
    }


    // delete
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteStudent(@RequestParam Long id){
        Boolean isDeleted = studentService.deleteStudent(id);
        if(!isDeleted){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Record Deleted");
    }

    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> deleteStudentSoftly(@PathVariable Long id) {
        Boolean isDeleted = studentService.deleteStudentSoftly(id);
        if(!isDeleted){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Record Deleted");
    }

}
