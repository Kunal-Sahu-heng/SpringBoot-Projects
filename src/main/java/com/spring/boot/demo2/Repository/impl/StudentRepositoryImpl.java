package com.spring.boot.demo2.Repository.impl;

import com.spring.boot.demo2.Entity.StudentEntity;
import com.spring.boot.demo2.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.Collections;
import java.util.List;

@Repository
public class StudentRepositoryImpl implements StudentRepository {
    @Autowired
    EntityManagerFactory entityManagerFactory;

    @PersistenceContext
    EntityManager entityManager;

    @Override
    @Transactional
    public boolean save(StudentEntity studentEntity) {
//        EntityManager entityManager= entityManagerFactory.createEntityManager();
//        EntityTransaction entityTransaction=entityManager.getTransaction();
//        entityManager.getTransaction().begin();
//        studentEntity=entityManager.merge(studentEntity);
//        entityTransaction.commit();
//        if(studentEntity.getId()==null){
//            return false;
//        }
//        return true;
//    }

        if (studentEntity.getId() == null) {
            entityManager.persist(studentEntity);
            return true;
        } else {
            entityManager.merge(studentEntity);
            return true;
        }
    }

    @Override
    @Transactional
    public StudentEntity get(Long id) {
        StudentEntity studentEntity=entityManager.find(StudentEntity.class,id);
        return studentEntity;
    }

    @Override
    public List<StudentEntity> getAll() {
        EntityManager entityManager1= entityManagerFactory.createEntityManager();
        EntityTransaction entityTransaction=entityManager1.getTransaction();
        entityManager1.getTransaction().begin();

        return entityManager1
                .createQuery("Select s from StudentEntity s",StudentEntity.class)
                .getResultList();

    }

    @Override
    @Transactional
    public boolean delete(Long id) {
        StudentEntity studentEntity=entityManager.find(StudentEntity.class,id);
        if(studentEntity!=null){
            entityManager.remove(studentEntity);
            return  true;
        }
        return false;
    }
}
