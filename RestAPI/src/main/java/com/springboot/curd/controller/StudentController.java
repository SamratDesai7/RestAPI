package com.springboot.curd.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.curd.DTO.AddStudentDto;
import com.springboot.curd.DTO.StudentDto;
import com.springboot.curd.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {

	@Autowired
	private StudentService studentService;

	@GetMapping("/")
	public ResponseEntity<List<StudentDto>> getallStudents() {

		return ResponseEntity.ok(studentService.getallStudents());
	}

	@GetMapping("/{id}")
	public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
		return ResponseEntity.ok(studentService.getStudentById(id));
	}

	@PostMapping("/insert")
	@Valid
	public ResponseEntity<StudentDto> createNewStudent(@RequestBody AddStudentDto addStudentDto) {

		return ResponseEntity.status(HttpStatus.CREATED).body(studentService.insertStudent(addStudentDto));
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
		studentService.deleteStudent(id);
		return ResponseEntity.noContent().build();
	}

	@PutMapping("/update/{id}")
	@Valid
	public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id, @RequestBody AddStudentDto addStudentDto) {
		return ResponseEntity.ok(studentService.updateStudent(id, addStudentDto));
	}

	@PatchMapping("/{id}")
	@Valid
	public ResponseEntity<StudentDto> updatepartialStudent(@PathVariable Long id,
			@RequestBody Map<String, Object> updates) {
		return ResponseEntity.ok(studentService.updatepartialStudent(id, updates));
	}
}
