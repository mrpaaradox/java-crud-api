package com.adityavyas.crudSpringBootDemo.service;

import com.adityavyas.crudSpringBootDemo.dto.CreateStudentRequestDTO;
import com.adityavyas.crudSpringBootDemo.dto.CreateStudentResponseDTO;
import com.adityavyas.crudSpringBootDemo.dto.UpdateStudentRequestDTO;
import com.adityavyas.crudSpringBootDemo.dto.UpdateStudentResponseDTO;
import com.adityavyas.crudSpringBootDemo.entity.Student;
import com.adityavyas.crudSpringBootDemo.exception.DuplicateResourceException;
import com.adityavyas.crudSpringBootDemo.exception.ResourceNotFoundException;
import com.adityavyas.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public CreateStudentResponseDTO createStudent(CreateStudentRequestDTO createStudentRequestDTO) {
       Student student = mapToEntity(createStudentRequestDTO);

        if(emailExists(student)){
            throw new DuplicateResourceException("Student with email id " + student.getEmail() + " already exists");
        }

        Student studentResponse = studentRepository.save(student);

       return mapToDTO(studentResponse);
    }

    public CreateStudentResponseDTO getStudent(Long id) {
        Student studenResponse = studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student with id " +  id + " not found" ));
        return mapToDTO(studenResponse);

    }

    public List<CreateStudentResponseDTO> getAllStudent() {
        List<Student> studentList =  studentRepository.findAllByDeletedIsFalse();

        return studentList.stream()
                    .map(this::mapToDTO)
                    .toList();
    }

    public UpdateStudentResponseDTO updateStudent(Long id, UpdateStudentRequestDTO studentRequest){
        Student existingStudent = studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with id " +  id + " not found"));

        existingStudent.setName(studentRequest.getName());
        existingStudent.setRollNo(studentRequest.getRollNo());
        existingStudent.setSubject(studentRequest.getSubject());
        existingStudent.setAge(studentRequest.getAge());
        existingStudent.setDeleted(false);
        existingStudent.setUpdatedAt(LocalDateTime.now());

        Student savedStudent = studentRepository.save(existingStudent);
        return mapToUpdateDTO(savedStudent);
    }

    public void deleteStudent(Long id) {
        Student studentToBeDeleted = studentRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with id " +  id + " not found"));

        studentRepository.delete(studentToBeDeleted);
    }

    public void deleteStudentSoftly(Long id){
        Student studentToBeDeleted = studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with id " +  id + " not found"));

        studentToBeDeleted.setDeleted(true);
        studentRepository.save(studentToBeDeleted);
    }

    private Student mapToEntity(CreateStudentRequestDTO createStudentRequestDTO){
        Student student = new Student();

        student.setName(createStudentRequestDTO.getName());
        student.setAge(createStudentRequestDTO.getAge());
        student.setEmail(createStudentRequestDTO.getEmail());
        student.setRollNo(createStudentRequestDTO.getRollNo());
        student.setSubject(createStudentRequestDTO.getSubject());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        student.setDeleted(false);

        return student;
    }

    private CreateStudentResponseDTO mapToDTO(Student student){
        CreateStudentResponseDTO responseDTO = new CreateStudentResponseDTO();

        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setAge(student.getAge());
        responseDTO.setEmail(student.getEmail());
        responseDTO.setRollNo(student.getRollNo());
        responseDTO.setSubject(student.getSubject());
        responseDTO.setCreatedAt(student.getCreatedAt());
        responseDTO.setUpdatedAt(student.getUpdatedAt());

        responseDTO.setMessage("Student saved successfully");

        return responseDTO;
    }

    private UpdateStudentResponseDTO mapToUpdateDTO(Student student){
        UpdateStudentResponseDTO responseDTO = new UpdateStudentResponseDTO();

        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setAge(student.getAge());
        responseDTO.setEmail(student.getEmail());
        responseDTO.setRollNo(student.getRollNo());
        responseDTO.setSubject(student.getSubject());
        responseDTO.setUpdatedAt(student.getUpdatedAt());

        responseDTO.setMessage("Student updated successfully");

        return responseDTO;
    }

    private boolean emailExists(Student student){

        // not indexed for millions of records so slow if put in prod.
        return studentRepository.existsByEmail(student.getEmail());
    }

}
