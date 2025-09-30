package com.nt.service;
/*
import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties.Http;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.nt.entity.Course;
import com.nt.repository.ICourseRepository;

@Service
public class CourseService {

	@Autowired
	private ICourseRepository repository;

	public List<Course> getAllCourse() {
		return repository.findAll();
	}

	public Course addCourse(Course course) {
		Course course2 = repository.findByCourseName(course.getCourseName());
		if (course2 != null) {
			return null;
		}

		return course2;
	}

	public Course getCourseById(Integer id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeErrorException(null));
		
	}

	public Course updateCourse(Integer id, Course newCourse) {
		getCourseById(id);
		return repository.save(newCourse);
	}

	public void deleteCourse(Integer id) {
		repository.deleteById(id);
	}
}
*/

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Course;
import com.nt.repository.ICourseRepository;

@Service
public class CourseService {

    @Autowired
    private ICourseRepository repository;

    public List<Course> getAllCourse() {
        return repository.findAll();
    }

    public Course addCourse(Course course) {
        Course existing = repository.findByCourseName(course.getCourseName());
        if (existing != null) {
            return null; 
        }
        return repository.save(course);
    }

    public Course getCourseById(Integer id) {
        return repository.findById(id).orElse(null);  
    }

    public Course updateCourse(Integer id, Course newCourse) {
        Course existing = getCourseById(id);
        if (existing == null) {
            return null; 
        }
        newCourse.setCourseId(id);
        return repository.save(newCourse);
    }

    public boolean deleteCourse(Integer id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}
