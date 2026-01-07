package com.example.demo.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Course 
{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private int duration; // weeks

    @ManyToMany(mappedBy = "courses")
    private List<Student> students = new ArrayList<>();
    
    

	public Course() 
	{
	}

	

	public Course(Long id, String title, int duration, List<Student> students) 
	{
		super();
		this.id = id;
		this.title = title;
		this.duration = duration;
		this.students = students;
	}


	public Long getId() 
	{
		return id;
	}

	public void setId(Long id) 
	{
		this.id = id;
	}

	public String getTitle() 
	{
		return title;
	}

	public void setTitle(String title) 
	{
		this.title = title;
	}

	public int getDuration() 
	{
		return duration;
	}

	public void setDuration(int duration) 
	{
		this.duration = duration;
	}

	public List<Student> getStudents() 
	{
		return students;
	}

	public void setStudents(List<Student> students) 
	{
		this.students = students;
	}

	
	
	
}
