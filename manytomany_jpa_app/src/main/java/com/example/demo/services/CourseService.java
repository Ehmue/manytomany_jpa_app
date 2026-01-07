package com.example.demo.services;

import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import com.example.demo.model.Course;
import com.example.demo.model.Student;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.StudentRepository;

import jakarta.transaction.Transactional;

@Service
public class CourseService 
{
	
	@Autowired
	private CourseRepository courseRepository;
	
	@Autowired
	private StudentRepository studentRepository;
	
	public List<Course> findAll() 
	{
		return courseRepository.findAll();
		
	}
	
	public Course save(Course course) 
	{
		return courseRepository.save(course);
	}

	public Course findById(Integer id) 
	{
		
		return courseRepository.findById(id).get();
		
	}
	
	@Transactional
	public boolean deleteById(Integer id) 
	{
		if (courseRepository.existsById(id)) 
		{
			Course course = courseRepository.findById(id).get();
			List<Student> students = studentRepository.findAll();
			for(Student student : students)
			{
				student.getCourses().remove(course);
			}
			courseRepository.delete(course);
			return true;
		}
		else 
		{
			return false;
		}
		
	}
	
}
