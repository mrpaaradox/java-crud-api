package com.adityavyas.crudSpringBootDemo.dto;

import jakarta.validation.constraints.*;

public class CreateStudentRequestDTO {
    @NotBlank(message = "Name cannot be blank")
    @Size(min = 2, max = 50, message = "name must be within 50 character long")
    private String name;

    @Min(value = 18)
    @Positive(message = "Age cannot be negative")
    private int age;

    @Email(message = "Please enter a valid email")
    private  String email;

    @NotNull(message = "Roll No cannot be null")
    @Positive(message = "Roll No cannot be negative")
    private  Integer rollNo;

    @NotEmpty(message = "Subject cannot be empty")
    private String subject;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

}
