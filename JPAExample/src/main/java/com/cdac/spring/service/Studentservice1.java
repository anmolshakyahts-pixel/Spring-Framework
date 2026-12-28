package com.cdac.spring.service;

import com.cdac.spring.entity.Student;

public interface Studentservice1 {
public Student insert(Student e);
public Iterable<Student > findAll();
public Student getById(int id);
public void deletebyId(int id);
public Student update(Student s);
}
