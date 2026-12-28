package com.cdac.spring.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cdac.spring.Repository.StudentRepository;
import com.cdac.spring.entity.Student;

@Service
public class Studentservice implements Studentservice1{

	final StudentRepository studentRepository;
	@Override
	public Student insert(Student e) {
		// TODO Auto-generated method stub
		return studentRepository.save(e);
	}

	@Override
	public Iterable<Student> findAll() {
		// TODO Auto-generated method stub
		return studentRepository.findAll();
	}

	@Override
	public Student getById(int id) {
		// TODO Auto-generated method stub
		Optional<Student> opt =studentRepository.findById(id);
		return opt.isPresent()?opt.get():null;
	}

	@Override
	public void deletebyId(int id) {
		// TODO Auto-generated method stub
		StudentRepository.deleteById(id);
	}

	@Override
	public Student update(Student s) {
		// TODO Auto-generated method stub
		Optional<Student> opt =StudentRepository.findById(s.getStu);
		
		return null;
	}
	

}
