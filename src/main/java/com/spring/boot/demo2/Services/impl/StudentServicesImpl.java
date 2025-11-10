package com.spring.boot.demo2.Services.impl;

import com.spring.boot.demo2.Entity.StudentEntity;
import com.spring.boot.demo2.Model.Student;
import com.spring.boot.demo2.Repository.StudentRepository;
import com.spring.boot.demo2.Services.StudentServices;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.beans.Beans;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class StudentServicesImpl implements StudentServices {
    @Autowired
    StudentRepository studentRepository;

    @Override
    public boolean save(Student student) {
        StudentEntity studentEntity=new StudentEntity();
        BeanUtils.copyProperties(student,studentEntity);
        studentRepository.save(studentEntity);
        return true;
    }

    @Override
    public Student get(Long id) {
        StudentEntity studentEntity=studentRepository.get(id);
        Student student=new Student();
        BeanUtils.copyProperties(studentEntity,student);
        return student;
    }

    @Override
    public List<Student> getAll() {
        List<StudentEntity> studentEntities= studentRepository.getAll();
        List<Student> students=new ArrayList<>();
        for(StudentEntity studentEntity:studentEntities){
            Student student=new Student();
            BeanUtils.copyProperties(studentEntity,student);
            students.add(student);
        }
        return students;
    }

    @Override
    public boolean update(Long id, Student newData) {
        StudentEntity studentEntity=studentRepository.get(id);
        if(studentEntity.id==null){
            return false;
        }

        studentEntity.setName(newData.getName());
        studentEntity.setStream(newData.getStream());
        studentRepository.save(studentEntity);
        return true;
    }

    @Override
    public boolean delete(Long id) {
        return studentRepository.delete(id);
    }
}
