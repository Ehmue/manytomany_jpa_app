package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.example.demo.model.Course;
import com.example.demo.model.Student;
import com.example.demo.services.CourseService;
import com.example.demo.services.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class StudentController 
{
	
	@Autowired
	private StudentService studentService;
	
	@Autowired
	private CourseService courseService;
	
	@GetMapping("/student")
	public String student(Model model) 
	{
		List<Student> students = studentService.findAll();
		model.addAttribute("students", students);
		return "student";
	}
	
	@GetMapping("/student/create")
	public String createStudent(Model model) 
	{
		List<Course> courses = courseService.findAll();
		model.addAttribute("courses", courses);
		
		Student student = new Student();
		model.addAttribute("student", student);
		return "student-create";
	}
	
	@PostMapping("/student/create")
	public String saveStudent(@ModelAttribute Student student) 
	{
		Student saveStudent = studentService.save(student);
		return "redirect:/student";
	}
	
	@GetMapping("/student/edit/{id}")
	public String editForm(Model model, @PathVariable Integer id) 
	{
		List<Course> courses = courseService.findAll();
		model.addAttribute("courses", courses);
		
		Student student = studentService.findById(id);
		model.addAttribute("student", student);
		return "student-edit";
	}
	
	@PostMapping("/student/edit")
	public String editProcess(@ModelAttribute Student student) 
	{
		Student editStudent = studentService.save(student);
		return "redirect:/student";
	}
	
	@GetMapping("/student/delete/{id}")
	public String deleteStudent(@PathVariable Integer id) 
	{
		boolean isDeleted = studentService.deleteById(id);
		return "redirect:/student";
	}
	
	
	

}
