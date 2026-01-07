package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.controllers.StudentController;
import com.example.demo.model.Student;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService 
{
	@Autowired
	private StudentRepository studentRepository;
	
	public List<Student> findAll()
	{
		return studentRepository.findAll();
	}
	public Student save(Student student) 
	{
		return studentRepository.save(student);
	}
	public Student findById(Integer id) 
	{
		return studentRepository.findById(id).get();
	}
	public boolean deleteById(Integer id) 
	{
		if (studentRepository.existsById(id)) 
		{
			studentRepository.deleteById(id);
			return true;
		}
		else 
		{
			return false;
		}
		
	}
}
