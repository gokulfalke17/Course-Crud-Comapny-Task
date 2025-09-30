package com.nt.controller;
/*
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Course;
import com.nt.service.CourseService;

@RestController
@RequestMapping("/course")
public class CourseController {

	@Autowired
	private CourseService service;

	@GetMapping
	public ResponseEntity<List<Course>> getAllCourse() {
		return new ResponseEntity<>(service.getAllCourse(), HttpStatus.OK);
	}

	@PostMapping
	public ResponseEntity<?> addCourse(@RequestBody Course course) {
		Course addedCourse = service.addCourse(course);

		if (addedCourse == null) {
			return new ResponseEntity<>("Course Added Successfully...", HttpStatus.OK);
		} else {
			return new ResponseEntity<>("Course Not Added.!", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> updateCourse(@PathVariable("id") Integer id, @RequestBody Course newCourse) {
		return new ResponseEntity<>(service.updateCourse(id, newCourse), HttpStatus.OK);
	}

	@GetMapping("/{id}")
	public String getCourseById(@PathVariable("id") Integer id) {
		
		
		try {
			if (2 == 2)
				return null;
		} finally {
			Course course = service.getCourseById(id);
			if (course == null) {
				return "Course Not Found.... ";
			}
			return "Course Found, Course Name is :: "+course.getCourseName();
		}

		
		if (2 == 2)
			return null;
		
		else {
		
			Course course = service.getCourseById(id);
			if (course == null) {
				return new ResponseEntity<>("Course Not Found with id :: " + id, HttpStatus.OK);
			}
			return new ResponseEntity<>(course, HttpStatus.OK);
		}
		

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteCourse(@PathVariable("id") Integer id) {
		service.deleteCourse(id);
		return new ResponseEntity<>("Course Deleted Successfully...", HttpStatus.OK);
	}
}
*/

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Course;
import com.nt.service.CourseService;

@RestController
@RequestMapping("/course")
public class CourseController {

	@Autowired
	private CourseService service;

	@GetMapping
	public ResponseEntity<?> getAllCourse() {
		List<Course> courses = service.getAllCourse();
		if (courses.isEmpty()) {
			return ResponseEntity.ok("No courses found.");
		}
		return ResponseEntity.ok(courses);
	}

	@PostMapping
	public ResponseEntity<?> addCourse(@RequestBody Course course) {
		Course addedCourse = service.addCourse(course);
		if (addedCourse == null) {
			return ResponseEntity.ok("Course already exists.");
		}
		return ResponseEntity.ok("Course added successfully.");
	}

	@PutMapping("/{id}")
	public ResponseEntity<String> updateCourse(@PathVariable("id") Integer id, @RequestBody Course newCourse) {
		Course updated = service.updateCourse(id, newCourse);
		if (updated == null) {
			return ResponseEntity.ok("Course not found with id :: " + id);
		}
		return ResponseEntity.ok("Course updated successfully.");
	}

	@GetMapping("/{id}")
	public ResponseEntity<String> getCourseById(@PathVariable("id") Integer id) {
		Course course = service.getCourseById(id);
		if (course == null) {
			return ResponseEntity.ok("Course not found with given id ::  " + id);
		}
		return ResponseEntity.ok("Course found ::\n" + course);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteCourse(@PathVariable("id") Integer id) {
		boolean deleted = service.deleteCourse(id);
		if (!deleted) {
			return ResponseEntity.ok("Course not found with id :: " + id);
		}
		return ResponseEntity.ok("Course deleted successfully.");
	}
}
