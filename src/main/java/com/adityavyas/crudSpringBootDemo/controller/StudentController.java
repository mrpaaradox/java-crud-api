package com.adityavyas.crudSpringBootDemo.controller;

import com.adityavyas.crudSpringBootDemo.entity.Student;
import com.adityavyas.crudSpringBootDemo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    // create
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        Student createdStudent = studentService.createStudent(student);
        return  ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent);
    }

    @GetMapping("/get")
    public ResponseEntity<Student> getStudent (@RequestParam Long id){
        Student studentResponse = studentService.getStudent(id);

        if(studentResponse == null){
            return ResponseEntity.notFound().build();
        }

        return  ResponseEntity.ok(studentResponse);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent(){
        List<Student> studentsList = studentService.getAllStudent();

        if(studentsList.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        return  ResponseEntity.ok(studentsList);
    }

    @PutMapping("/update")
    public ResponseEntity<Student> updateStudent (@RequestParam Long id, @RequestBody Student studentRequest){
        Student studentResponse = studentService.updateStudent(id, studentRequest);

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
