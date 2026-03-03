package com.springboot.curd.service;

import java.util.List;
import java.util.Map;

import com.springboot.curd.DTO.AddStudentDto;
import com.springboot.curd.DTO.StudentDto;

public interface StudentService {

	List<StudentDto> getallStudents();

	StudentDto getStudentById(Long id);

	StudentDto insertStudent(AddStudentDto addStudentDto);

	void deleteStudent(Long id);


	StudentDto updateStudent(Long id, AddStudentDto addStudentDto);

	StudentDto updatepartialStudent(Long id, Map<String, Object> updates);
}
