package com.springboot.curd.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.curd.entity.Studenttbl;
@Repository
public interface StudentRepository extends JpaRepository<Studenttbl	, Long> {	
}
