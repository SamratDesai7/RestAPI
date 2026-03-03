package com.springboot.curd.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AddStudentDto {

	@NotBlank(message = "Name is Required")
	@Size(min = 3, max = 30,message = "name should be bigger than 3 and smaller than 30")
	private String name;
	@Email
	@NotBlank(message = "Email is Required")
	private String email;

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public AddStudentDto( String name, String email) {
		super();
		this.name = name;
		this.email = email;
	}
	public AddStudentDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
