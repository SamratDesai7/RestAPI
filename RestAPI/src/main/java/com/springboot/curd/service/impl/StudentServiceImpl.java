package com.springboot.curd.service.impl;

import com.springboot.curd.entity.Studenttbl;

import java.util.List;
import java.util.Map;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.curd.DTO.AddStudentDto;
import com.springboot.curd.DTO.StudentDto;
import com.springboot.curd.repository.StudentRepository;
import com.springboot.curd.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepository studentRepository;
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public List<StudentDto> getallStudents() {
		List<Studenttbl> studenttbl = studentRepository.findAll();
		return studenttbl.stream().map(s -> modelMapper.map(s, StudentDto.class)).toList();
	}

	@Override
	public StudentDto getStudentById(Long id) {

		Studenttbl student = studentRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Student not Found With id " + id));
		return modelMapper.map(student, StudentDto.class);
	}

	@Override
	public StudentDto insertStudent(AddStudentDto addStudentDto) {
		Studenttbl newStudenttbl = modelMapper.map(addStudentDto, Studenttbl.class);
		Studenttbl studenttbl = studentRepository.save(newStudenttbl);
		return modelMapper.map(studenttbl, StudentDto.class);
	}

	@Override
	public void deleteStudent(Long id) {
		if (!(studentRepository.existsById(id))) {
			throw new IllegalArgumentException("Student not found with id " + id);
		}
		studentRepository.deleteById(id);
	}

	@Override
	public StudentDto updateStudent(Long id, AddStudentDto addStudentDto) {
		Studenttbl student = studentRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Student not Found With id " + id));
		modelMapper.map(addStudentDto, student);
		studentRepository.save(student);
		return modelMapper.map(student, StudentDto.class);
	}

	@Override
	public StudentDto updatepartialStudent(Long id, Map<String, Object> updates) {
		Studenttbl student = studentRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Student not Found With id " + id));
		updates.forEach((field, value) -> {
			switch (field) {
			case "name":
				student.setName((String) value);
				break;

			case "email":
				student.setEmail((String) value);
				break;
			default:
				throw new IllegalArgumentException("no matching field");

			}
		});
		return modelMapper.map(student, StudentDto.class);
	}

}
