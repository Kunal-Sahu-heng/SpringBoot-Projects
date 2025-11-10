package com.spring.boot.demo2.Repository;

import com.spring.boot.demo2.Entity.StudentEntity;

import java.util.List;

public interface StudentRepository {
   boolean save(StudentEntity studentEntity);
   StudentEntity get(Long id);
   List<StudentEntity> getAll();
   boolean delete(Long id);
}
