package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.Course;
import com.example.demo.model.Student;
import com.example.demo.services.CourseService;
import com.example.demo.services.StudentService;



@Controller
public class CourseController
{
	@Autowired
	private StudentService studentService;
	
	@Autowired
	private CourseService courseService;
	
	@GetMapping("/course")
	public String student(Model model) 
	{
		List<Course> courses = courseService.findAll();
		model.addAttribute("courses", courses);
		return "course";
	}
	
	@GetMapping("/course/create")
	public String createCourse(Model model) 
	{
		List<Student> students = studentService.findAll();
		model.addAttribute("students", students);
		
		Course course = new Course();
		model.addAttribute("course", course);
		return "course-create";
	}
	
	@PostMapping("/course/create")
	public String saveCourse(@ModelAttribute Course course) 
	{
		Course saveCourse = courseService.save(course);
		return "redirect:/course";
	}
	
	@GetMapping("/course/edit/{id}")
	public String editForm(Model model, @PathVariable Integer id) 
	{
		Course course = courseService.findById(id);
		model.addAttribute("course", course);
		return "course-edit";
	}
	
	@PostMapping("/course/edit")
	public String editProcess(@ModelAttribute Course course) 
	{
		Course editCourse = courseService.save(course);
		return "redirect:/course";
	}
	
	@GetMapping("/course/delete/{id}")
	public String deleteCourse(@PathVariable Integer id) 
	{
		boolean isDeleted = courseService.deleteById(id);
		return "redirect:/course";
	}

}
