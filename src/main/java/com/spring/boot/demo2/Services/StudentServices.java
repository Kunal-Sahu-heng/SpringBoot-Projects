package com.spring.boot.demo2.Services;

import com.spring.boot.demo2.Model.Student;

import java.util.List;

public interface StudentServices{
    boolean save(Student student);
    Student get(Long id);
    List<Student> getAll();
    boolean update(Long id,Student newData);
    boolean delete(Long id);
}
