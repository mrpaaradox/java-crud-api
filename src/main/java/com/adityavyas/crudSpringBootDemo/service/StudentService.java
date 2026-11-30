package com.adityavyas.crudSpringBootDemo.service;

import com.adityavyas.crudSpringBootDemo.entity.Student;
import com.adityavyas.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentRequest) {
        studentRequest.setDeleted(false);
        Student studentResponse = studentRepository.save(studentRequest);
        return  studentResponse;
    }

    public Student getStudent(Long id) {
        Optional<Student> studentResponse = studentRepository.findByIdAndDeletedIsFalse(id);

        if(studentResponse.isPresent()){
            return studentResponse.get();
        }

        return null;
    }

    public List<Student> getAllStudent() {
        return studentRepository.findAllByDeletedIsFalse();
    }

    public Student updateStudent(Long id, Student studentRequest){
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if(existingStudent.isEmpty()){
            return null;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentRequest.getName());
        studentToSave.setRollNo(studentRequest.getRollNo());
        studentToSave.setSubject(studentRequest.getSubject());
        studentToSave.setAge(studentRequest.getAge());
        studentToSave.setDeleted(false);

        return studentRepository.save(studentToSave);
    }

    public Boolean deleteStudent(Long id) {
        Boolean isStudent = studentRepository.existsById(id);
        if(!isStudent){
            return  false;
        }

        studentRepository.deleteById(id);
        return true;
    }

    public Boolean deleteStudentSoftly(Long id){
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if(existingStudent.isEmpty()){
            return false;
        }

        Student studentToSave = existingStudent.get();
        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);

        return  true;
    }

}
